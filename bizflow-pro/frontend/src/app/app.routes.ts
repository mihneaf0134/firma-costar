import { Routes } from '@angular/router';
import { LandingComponent } from './landing/landing';
import {LoginFormComponent} from './login-form/login-form';
import {ContactFormComponent} from './contact-form/contact-form';

export const routes: Routes = [
  { path: '', component: LandingComponent },
  { path: 'login-form', component: LoginFormComponent },
  { path:'contact-form', component: ContactFormComponent }
];
