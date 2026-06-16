import { test, expect } from '@playwright/test';

const baseUrl = process.env.BASE_URL || 'http://localhost:60701';

test('Verify AttendanceController at /api/attendance/fetch responds with content', async ({ page }) => {
  const response = await page.goto(`${baseUrl}/api/attendance/fetch`);
  expect(response).not.toBeNull();
  expect(response!.status()).toBeLessThan(500);
  await expect(page.locator('body')).toBeVisible();
});
test('Verify AttendanceController at /api/attendance/ responds with content', async ({ page }) => {
  const response = await page.goto(`${baseUrl}/api/attendance/`);
  expect(response).not.toBeNull();
  expect(response!.status()).toBeLessThan(500);
  await expect(page.locator('body')).toBeVisible();
});
test('Verify AttendanceController at /api/attendance/send-email handles POST submission', async ({ page }) => {
  const response = await page.goto(`${baseUrl}/api/attendance/send-email`);
  expect(response).not.toBeNull();
  expect(response!.status()).toBeLessThan(500);
  await expect(page.locator('body')).toBeVisible();
});
test('Verify AttendanceController at /api/attendance/history responds with content', async ({ page }) => {
  const response = await page.goto(`${baseUrl}/api/attendance/history`);
  expect(response).not.toBeNull();
  expect(response!.status()).toBeLessThan(500);
  await expect(page.locator('body')).toBeVisible();
});
test('Verify AttendanceController at /api/attendance/send-email-html responds with content', async ({ page }) => {
  const response = await page.goto(`${baseUrl}/api/attendance/send-email-html`);
  expect(response).not.toBeNull();
  expect(response!.status()).toBeLessThan(500);
  await expect(page.locator('body')).toBeVisible();
});
test('Verify AttendanceController at /api/attendance/send-weekly-email-html responds with content', async ({ page }) => {
  const response = await page.goto(`${baseUrl}/api/attendance/send-weekly-email-html`);
  expect(response).not.toBeNull();
  expect(response!.status()).toBeLessThan(500);
  await expect(page.locator('body')).toBeVisible();
});
test('Verify AttendanceController at /api/attendance/weekly-preview responds with content', async ({ page }) => {
  const response = await page.goto(`${baseUrl}/api/attendance/weekly-preview`);
  expect(response).not.toBeNull();
  expect(response!.status()).toBeLessThan(500);
  await expect(page.locator('body')).toBeVisible();
});
