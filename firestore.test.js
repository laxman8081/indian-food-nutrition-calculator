const {
  initializeTestEnvironment,
  assertFails,
  assertSucceeds,
} = require("@firebase/rules-unit-testing");
const { test, before, after, beforeEach } = require("node:test");
const fs = require("node:fs");

let testEnv;
const PROJECT_ID = process.env.GCP_PROJECT || "demo-no-project";
const ALICE_UID = "alice_user_1";
const BOB_UID = "bob_user_2";

const [emulatorHost, emulatorPortStr] = (process.env.FIRESTORE_EMULATOR_HOST || "127.0.0.1:8085").split(":");
const emulatorPort = parseInt(emulatorPortStr, 10);

before(async () => {
  const rules = fs.readFileSync("./firestore.rules", "utf8");
  testEnv = await initializeTestEnvironment({
    projectId: PROJECT_ID,
    firestore: {
      rules,
      host: emulatorHost,
      port: emulatorPort,
    },
  });
});

after(async () => {
  if (testEnv) {
    await testEnv.cleanup();
  }
});

beforeEach(async () => {
  if (testEnv) {
    await testEnv.clearFirestore();
  }
});

function validMealLogPayload(uid, dateOffsetMs = -1000) {
  const ts = new Date(Date.now() + dateOffsetMs);
  return {
    userId: uid,
    foodId: "indian_roti_wheat",
    foodName: "Whole Wheat Roti",
    foodNameHindi: "गेहूँ की रोटी",
    category: "INDIAN_MEALS",
    mealType: "LUNCH",
    dateKey: "2026-12-10",
    unit: "PIECES",
    quantityValue: 2,
    gramsEquivalent: 70,
    calories: 210,
    proteinG: 6.2,
    carbsG: 41.0,
    fatG: 2.1,
    fiberG: 5.4,
    sugarG: 0.8,
    calciumMg: 21.0,
    ironMg: 1.9,
    source: "IFCT 2017 / INDB",
    confidence: "VERIFIED",
    createdAt: ts,
    updatedAt: ts,
  };
}

function validCustomFoodPayload(uid, dateOffsetMs = -1000) {
  const ts = new Date(Date.now() + dateOffsetMs);
  return {
    userId: uid,
    name: "Homemade Besan Chilla",
    hindiName: "बेसन चीला",
    category: "INDIAN_MEALS",
    foodState: "PREPARED",
    servingLabel: "1 chilla (60g)",
    servingGrams: 60,
    caloriesPer100g: 215,
    proteinPer100g: 10.2,
    carbsPer100g: 26.5,
    fatPer100g: 7.4,
    fiberPer100g: 4.8,
    sugarPer100g: 1.2,
    calciumMg: 42.0,
    ironMg: 2.6,
    source: "User Custom Recipe",
    createdAt: ts,
    updatedAt: ts,
  };
}

test("Unauthenticated user cannot read or write mealLogs or customFoods", async () => {
  const unauthDb = testEnv.unauthenticatedContext().firestore();
  await assertFails(unauthDb.collection(`users/${ALICE_UID}/mealLogs`).get());
  await assertFails(
    unauthDb.collection(`users/${ALICE_UID}/mealLogs`).doc("log_1").set(validMealLogPayload(ALICE_UID))
  );
  await assertFails(unauthDb.collection(`users/${ALICE_UID}/customFoods`).get());
  await assertFails(
    unauthDb.collection(`users/${ALICE_UID}/customFoods`).doc("food_1").set(validCustomFoodPayload(ALICE_UID))
  );
});

test("Owner can create, list, update, and delete mealLogs matching Kotlin schema", async () => {
  const aliceDb = testEnv.authenticatedContext(ALICE_UID).firestore();
  const col = aliceDb.collection(`users/${ALICE_UID}/mealLogs`);

  await assertSucceeds(col.doc("log_1").set(validMealLogPayload(ALICE_UID, -5000)));
  await assertSucceeds(col.get());

  // Partial update of quantity & calculated nutrients
  await assertSucceeds(
    col.doc("log_1").update({
      mealType: "DINNER",
      unit: "GRAMS",
      quantityValue: 105,
      gramsEquivalent: 105,
      calories: 315,
      proteinG: 9.3,
      carbsG: 61.5,
      fatG: 3.15,
      fiberG: 8.1,
      sugarG: 1.2,
      updatedAt: new Date(Date.now() - 1000),
    })
  );

  // Reject immutable createdAt mutation
  await assertFails(
    col.doc("log_1").update({
      createdAt: new Date(Date.now() - 500),
      updatedAt: new Date(Date.now() - 500),
    })
  );

  // Reject unexpected @DocumentId `id` field
  const withId = { ...validMealLogPayload(ALICE_UID, -5000), id: "log_2" };
  await assertFails(col.doc("log_2").set(withId));

  // Reject future timestamp
  await assertFails(col.doc("log_3").set(validMealLogPayload(ALICE_UID, 60000)));

  await assertSucceeds(col.doc("log_1").delete());
});

test("Owner can create, list, update, and delete customFoods", async () => {
  const aliceDb = testEnv.authenticatedContext(ALICE_UID).firestore();
  const col = aliceDb.collection(`users/${ALICE_UID}/customFoods`);

  await assertSucceeds(col.doc("cf_1").set(validCustomFoodPayload(ALICE_UID, -5000)));
  await assertSucceeds(col.get());

  await assertSucceeds(
    col.doc("cf_1").update({
      caloriesPer100g: 225,
      updatedAt: new Date(Date.now() - 1000),
    })
  );

  // Reject shadow ghost field
  await assertFails(
    col.doc("cf_2").set({ ...validCustomFoodPayload(ALICE_UID, -5000), isVerifiedAdmin: true })
  );

  await assertSucceeds(col.doc("cf_1").delete());
});

test("Cross-user access to mealLogs and customFoods is denied", async () => {
  await testEnv.withSecurityRulesDisabled(async (ctx) => {
    const db = ctx.firestore();
    await db.collection(`users/${BOB_UID}/mealLogs`).doc("bob_log").set(validMealLogPayload(BOB_UID, -5000));
    await db.collection(`users/${BOB_UID}/customFoods`).doc("bob_food").set(validCustomFoodPayload(BOB_UID, -5000));
  });

  const aliceDb = testEnv.authenticatedContext(ALICE_UID).firestore();
  await assertFails(aliceDb.collection(`users/${BOB_UID}/mealLogs`).get());
  await assertFails(aliceDb.collection(`users/${BOB_UID}/mealLogs`).doc("bob_log").get());
  await assertFails(aliceDb.collection(`users/${BOB_UID}/mealLogs`).doc("bob_log").delete());
  await assertFails(aliceDb.collection(`users/${BOB_UID}/customFoods`).get());
  await assertFails(aliceDb.collection(`users/${BOB_UID}/customFoods`).doc("bob_food").get());
});
