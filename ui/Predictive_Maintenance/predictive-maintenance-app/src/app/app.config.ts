import {
  ApplicationConfig,
} from '@angular/core';
import { provideHttpClient, withInterceptors } from '@angular/common/http';
import { provideRouter } from '@angular/router';
import { appRoutes } from './app.routes';
import { provideHighcharts } from 'highcharts-angular';
import * as Highcharts from 'highcharts';
import { authInterceptor } from '@pm-monorepo/data-access';

export const appConfig: ApplicationConfig = {
  providers: [
    provideHttpClient(withInterceptors([authInterceptor])),
    provideRouter(appRoutes),
    provideHighcharts({ instance: () => Promise.resolve(Highcharts) })
  ],
};
