**Test Plan for Migrated Java Project**

**Unit Test Inventory:**

1. `ProjectApplication`:
	* `main` method: assert that `SpringApplication.run` is called with correct arguments.
2. `AttendanceController`:
	* `buildSummary` method: assert that summary string is correctly formatted.
	* `sendAttendanceEmailHtml` method: assert that email is sent successfully.
3. `AttendanceCronPM`:
	* `sendDailyEmail` method: assert that daily email is sent successfully.

**Automated Test Plan:**

1. Integration tests:
	* Test attendance data is correctly retrieved from SOAP client.
	* Test attendance data is correctly processed and stored in database.
	* Test weekly attendance report is generated correctly.
2. API checks:
	* Test attendance API endpoint returns correct data.
	* Test attendance API endpoint handles errors correctly.
3. Regression suite:
	* Test attendance data is correctly updated when user submits new attendance record.
	* Test attendance data is correctly deleted when user deletes attendance record.

**Manual Test Cases:**

1. User flow: Create new attendance record
	* Steps:
		1. Log in to application.
		2. Click on "Create new attendance record" button.
		3. Fill in attendance record form.
		4. Submit form.
	* Expected result: Attendance record is created successfully.
2. User flow: View attendance report
	* Steps:
		1. Log in to application.
		2. Click on "View attendance report" button.
		3. Select date range.
		4. Click on "Generate report" button.
	* Expected result: Attendance report is generated correctly.
3. User flow: Send daily email
	* Steps:
		1. Log in to application.
		2. Click on "Send daily email" button.
	* Expected result: Daily email is sent successfully.

**Version-Migration Focus:**

1. Tests likely to break due to dependency/runtime version changes:
	* Tests that use deprecated methods or classes.
	* Tests that rely on specific behavior of older versions of dependencies.
	* Tests that use outdated libraries or frameworks.
2. Tests to update:
	* Update tests to use new methods or classes.
	* Update tests to handle changes in behavior of dependencies.
	* Update tests to use updated libraries or frameworks.