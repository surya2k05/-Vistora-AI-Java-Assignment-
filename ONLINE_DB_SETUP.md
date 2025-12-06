# How to use an Online MySQL Database

## Option 1: Rfam Public Database (Try this first)
I have already configured this for you. It uses port **4497**.
*   **Host**: `mysql-rfam-public.ebi.ac.uk`
*   **User**: `rfamro`
*   **Database**: `Rfam`

## Option 2: FreeSQLDatabase.com (If Option 1 fails)
If the public one is blocked by your internet provider, create your own:

1.  Go to [https://www.freesqldatabase.com/](https://www.freesqldatabase.com/).
2.  Click **"Register"** and create an account.
3.  Click **"Start Database"** (or "Create Database").
4.  Select a **location** closer to you (e.g., Asia or Europe).
5.  You will get an email with:
    *   **Host** (e.g., `sql.freesqldatabase.com`)
    *   **Database Name** (e.g., `sql1234567`)
    *   **User** (e.g., `sql1234567`)
    *   **Password**

### Update Config
Open `crawler-config.json` and fill it in:
```json
{
  "database": {
    "url": "jdbc:mysql://sql.freesqldatabase.com:3306/YOUR_DB_NAME",
    "username": "YOUR_USER",
    "password": "YOUR_PASSWORD",
    "driverClassName": "com.mysql.cj.jdbc.Driver"
  },
  ...
}
```
