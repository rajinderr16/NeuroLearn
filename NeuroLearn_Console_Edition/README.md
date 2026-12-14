# NeuroLearn — Console Edition
Java 17+ and MySQL. No GUI or browser required.

1. Start MySQL and import database/neurolearn.sql if not already imported. Do not reimport over existing data without a backup.
2. Open this folder in VS Code and open a terminal.
3. Run ` .\run-windows.bat ` and enter your MySQL root password when prompted (visible input). Alternatively set NEUROLEARN_DB_PASSWORD in the environment before running. Change USER in DB.java if needed.
4. Sign in with an existing account or create one.

The bundled JDBC driver is used by the Windows launcher; Maven is optional. Set NO_COLOR=1 to disable ANSI colors. Focus timer is an elapsed-time stopwatch; select Refresh to display current elapsed time. Leaving the timer resets the session. Existing SQL schema and question bank are unchanged. Existing password hashes remain compatible.
