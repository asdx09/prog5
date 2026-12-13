import { Routes } from '@angular/router';
import { Etlap } from './etlap/etlap';
import { Login } from './login/login';
import { Admin } from './admin/admin';
import { authGuard } from './services/auth.guard';

export const routes: Routes = [
    { path: '', component: Etlap },
    { path: 'admin/login', component: Login },
    { path: 'admin', component: Admin, canActivate: [authGuard] },
    { path: '**', redirectTo: '' }
];
