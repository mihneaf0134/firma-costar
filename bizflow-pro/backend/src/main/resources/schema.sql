CREATE TABLE Users (
     id SERIAL PRIMARY KEY,
     username VARCHAR(100) UNIQUE,
     email VARCHAR(255) UNIQUE NOT NULL,
     hashed_pass TEXT NOT NULL,
     firstName VARCHAR(255) NOT NULL,
     lastName VARCHAR(255) NOT NULL,
     created_at TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP,
     type SERIAL,
     company SERIAL,
     FOREIGN KEY(type) REFERENCES user_types(id),
     FOREIGN KEY(company) REFERENCES companies(id)
);


CREATE TABLE user_types (
    id SERIAL PRIMARY KEY,
    type VARCHAR(100) UNIQUE NOT NULL,
)

CREATE TABLE companies (
    id SERIAL PRIMARY KEY,
    name VARCHAR(100) UNIQUE NOT NULL,
    created_at TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP
)

-- 1. Create an ENUM for the status workflow
-- This enforces that the status can only be one of these three values.
CREATE TYPE report_status AS ENUM ('DRAFT', 'SUBMITTED', 'VERIFIED');

-- 2. Update the existing Companies table
-- We need to know when their fiscal year starts (e.g., Jan = 1, April = 4)
ALTER TABLE companies
    ADD COLUMN fiscal_year_start_month INT DEFAULT 1 CHECK (fiscal_year_start_month BETWEEN 1 AND 12);

-- 3. Create the Monthly Financial Records table
CREATE TABLE monthly_financial_records (
                                           id SERIAL PRIMARY KEY,
                                           company_id INT NOT NULL,

    -- The first day of the month being reported (e.g., '2023-11-01')
                                           reporting_date DATE NOT NULL,
                                           currency VARCHAR(3) DEFAULT 'USD',

    -- Income
                                           revenue DECIMAL(15, 2) DEFAULT 0.00,

    -- Expenses
                                           cogs DECIMAL(15, 2) DEFAULT 0.00, -- Cost of Goods Sold
                                           opex DECIMAL(15, 2) DEFAULT 0.00, -- Operating Expenses (Salaries, Rent, etc.)

    -- Taxes
                                           tax_liability DECIMAL(15, 2) DEFAULT 0.00, -- Estimated tax owed
                                           taxes_paid DECIMAL(15, 2) DEFAULT 0.00,    -- Actual tax paid out

    -- Budget vs Actual (Crucial for your "Cost Savings" requirement)
                                           budgeted_spend DECIMAL(15, 2) DEFAULT 0.00,
                                           actual_spend DECIMAL(15, 2) DEFAULT 0.00,

    -- Computed Column: Automatically calculates savings (Postgres 12+)
    -- If using an older version, remove this line and calculate in code/view.
                                           cost_savings DECIMAL(15, 2) GENERATED ALWAYS AS (budgeted_spend - actual_spend) STORED,

    -- Workflow Management
                                           status report_status DEFAULT 'DRAFT',
                                           locked BOOLEAN DEFAULT FALSE, -- Set to TRUE when fiscal year is archived

                                           created_at TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP,
                                           updated_at TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP,

    -- Relationships and Constraints
                                           FOREIGN KEY (company_id) REFERENCES companies(id) ON DELETE CASCADE,
    -- Ensures a company cannot have two records for the same month
                                           UNIQUE (company_id, reporting_date)
);

-- 4. Create the Fiscal Year Archives table
-- This stores the "frozen" snapshots after a year is finished.
CREATE TABLE fiscal_year_archives (
                                      id SERIAL PRIMARY KEY,
                                      company_id INT NOT NULL,
                                      fiscal_year INT NOT NULL, -- e.g., 2024

    -- Aggregated Data (Sum of the 12 monthly records)
                                      total_revenue DECIMAL(20, 2),
                                      total_spend DECIMAL(20, 2),
                                      total_savings DECIMAL(20, 2),
                                      net_profit DECIMAL(20, 2),

    -- Audit Trail
                                      is_audited BOOLEAN DEFAULT FALSE, -- Has the admin verified this year?
                                      archived_at TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP,

                                      FOREIGN KEY (company_id) REFERENCES companies(id) ON DELETE CASCADE,
                                      UNIQUE (company_id, fiscal_year)
);

-- Indexing for performance
-- We often query by company and date range, so let's index those.
CREATE INDEX idx_monthly_company_date ON monthly_financial_records(company_id, reporting_date);
CREATE INDEX idx_monthly_status ON monthly_financial_records(status);
