import { Routes } from '@angular/router';
import { LandingComponent } from './landing/landing';
import {LoginFormComponent} from './login-form/login-form';
import {ContactFormComponent} from './contact-form/contact-form';
import {ClientRequestsComponent} from './client-requests/client-requests';
import {CompaniesManagementComponent} from './companies-management/companies-management';
import {FinancePageComponent} from './finance-page/finance-page';
import {UsersManagementComponent} from './users-management/users-management';
import {InvoicesPageComponent} from './invoices-page/invoices-page';
import {ProfilePageComponent} from './profile-page/profile-page';
import {ContactPageComponent} from './contact-page/contact-page';
import {PrivacyPageComponent} from './privacy-page/privacy-page';
import {TermsPageComponent} from './terms-page/terms-page';


export const routes: Routes = [
  { path: '', component: LandingComponent },
  { path: 'login-form', component: LoginFormComponent },
  { path:'contact-form', component: ContactFormComponent },
  { path:'client-requests', component: ClientRequestsComponent },
  { path:'companies-management', component: CompaniesManagementComponent },
  { path:'finance-page', component: FinancePageComponent },
  { path:'invoices-page', component: InvoicesPageComponent },
  { path:'users-management', component: UsersManagementComponent },
  { path:'profile', component: ProfilePageComponent },
  { path: 'termeni-si-conditii', component: TermsPageComponent },
  { path: 'confidentialitate', component: PrivacyPageComponent },
  { path: 'contact', component: ContactPageComponent }
];
