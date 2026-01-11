import { ApplicationConfig, APP_INITIALIZER, importProvidersFrom, provideZoneChangeDetection } from '@angular/core';
import { provideRouter } from '@angular/router';
import { routes } from './app.routes';
import { provideHttpClient, withInterceptorsFromDi } from '@angular/common/http';
import { KeycloakAngularModule, KeycloakService } from 'keycloak-angular';

function initializeKeycloak(keycloak: KeycloakService) {
  return () =>
    keycloak.init({
      config: {
        url: 'http://localhost:8080',
        realm: 'global',
        clientId: 'global'
      },
      initOptions: {
        // OPTION 1 : Force la connexion au démarrage (plus besoin de fichier HTML)
        onLoad: 'login-required',

        // OPTION 2 : Si vous voulez des pages publiques, utilisez 'check-sso'
        // mais retirez simplement la ligne silentCheckSsoRedirectUri
        // onLoad: 'check-sso',

        checkLoginIframe: false // Désactive l'iframe pour éviter les problèmes de cross-origin
      },
      // Important pour que le Token soit ajouté aux requêtes HTTP vers votre Gateway
      enableBearerInterceptor: true,
      bearerExcludedUrls: ['/assets']
    });
}

export const appConfig: ApplicationConfig = {
  providers: [
    provideZoneChangeDetection({ eventCoalescing: true }),
    provideRouter(routes),

    // Active les intercepteurs pour que Keycloak injecte le JWT
    provideHttpClient(withInterceptorsFromDi()),

    importProvidersFrom(KeycloakAngularModule),

    {
      provide: APP_INITIALIZER,
      useFactory: initializeKeycloak,
      multi: true,
      deps: [KeycloakService]
    }
  ]
};
