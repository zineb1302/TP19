// Alternative — Configuration dynamique
// Pour utiliser la configuration dynamique, remplacer le bean RouteLocator 
// dans GatewayApplication.java par ce code:

/*
import org.springframework.cloud.client.discovery.ReactiveDiscoveryClient;
import org.springframework.cloud.gateway.discovery.DiscoveryClientRouteDefinitionLocator;
import org.springframework.cloud.gateway.discovery.DiscoveryLocatorProperties;
import org.springframework.context.annotation.Bean;

@Bean
DiscoveryClientRouteDefinitionLocator routesDynamique(
        ReactiveDiscoveryClient rdc, DiscoveryLocatorProperties dlp){
    return new DiscoveryClientRouteDefinitionLocator(rdc, dlp);
}
*/

// Avec cette configuration, l'accès se fait par nom de service:
// http://localhost:8888/SERVICE-CLIENT/clients


