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
    id INT PRIMARY KEY,
    type VARCHAR(100) UNIQUE NOT NULL,
)

CREATE TABLE companies (
    id SERIAL PRIMARY KEY,
    name VARCHAR(100) UNIQUE NOT NULL,
    created_at TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP
)


CREATE TYPE report_status AS ENUM ('DRAFT', 'SUBMITTED', 'VERIFIED');


ALTER TABLE companies
    ADD COLUMN fiscal_year_start_month INT DEFAULT 1 CHECK (fiscal_year_start_month BETWEEN 1 AND 12);


CREATE TABLE monthly_financial_records (
                                           id SERIAL PRIMARY KEY,
                                           company_id INT NOT NULL,

                                           reporting_date DATE NOT NULL,
                                           currency VARCHAR(3) DEFAULT 'USD',

                                           revenue DECIMAL(15, 2) DEFAULT 0.00,

                                           cogs DECIMAL(15, 2) DEFAULT 0.00,
                                           opex DECIMAL(15, 2) DEFAULT 0.00,

                                           tax_liability DECIMAL(15, 2) DEFAULT 0.00,
                                           taxes_paid DECIMAL(15, 2) DEFAULT 0.00,

                                           budgeted_spend DECIMAL(15, 2) DEFAULT 0.00,
                                           actual_spend DECIMAL(15, 2) DEFAULT 0.00,


                                           cost_savings DECIMAL(15, 2) GENERATED ALWAYS AS (budgeted_spend - actual_spend) STORED,

                                           status report_status DEFAULT 'DRAFT',
                                           locked BOOLEAN DEFAULT FALSE,

                                           created_at TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP,
                                           updated_at TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP,

                                           FOREIGN KEY (company_id) REFERENCES companies(id) ON DELETE CASCADE,
                                           UNIQUE (company_id, reporting_date)
);


CREATE TABLE fiscal_year_archives (
                                      id SERIAL PRIMARY KEY,
                                      company_id INT NOT NULL,
                                      fiscal_year INT NOT NULL,

                                      total_revenue DECIMAL(20, 2),
                                      total_spend DECIMAL(20, 2),
                                      total_savings DECIMAL(20, 2),
                                      net_profit DECIMAL(20, 2),

                                      is_audited BOOLEAN DEFAULT FALSE,
                                      archived_at TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP,

                                      FOREIGN KEY (company_id) REFERENCES companies(id) ON DELETE CASCADE,
                                      UNIQUE (company_id, fiscal_year)
);


CREATE INDEX idx_monthly_company_date ON monthly_financial_records(company_id, reporting_date);
CREATE INDEX idx_monthly_status ON monthly_financial_records(status);

CREATE TYPE invoice_status AS ENUM ('PAID', 'UNPAID');
CREATE TABLE invoices (
                          id SERIAL PRIMARY KEY,
                          invoice_number VARCHAR(100) NOT NULL,
                          issue_date DATE NOT NULL,
                          amount DECIMAL(15, 2) NOT NULL,
                          status invoice_status DEFAULT 'UNPAID',
                          company_id INT,
                          FOREIGN KEY (company_id) REFERENCES companies(id) ON DELETE SET NULL,
                          UNIQUE (invoice_number, company_id)
);
