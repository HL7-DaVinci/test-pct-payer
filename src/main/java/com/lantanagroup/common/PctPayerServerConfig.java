package com.lantanagroup.common;

import ca.uhn.fhir.context.FhirContext;
import ca.uhn.fhir.jpa.searchparam.matcher.SearchParamMatcher;
import ca.uhn.fhir.jpa.topic.SubscriptionTopicDispatcher;
import com.lantanagroup.notification.SubscriptionNotificationInterceptor;
import io.opentelemetry.api.GlobalOpenTelemetry;
import io.opentelemetry.api.OpenTelemetry;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * Beans the PCT payer server adds on top of the HAPI starter. The starter picks this
 * class up through hapi.fhir.custom-bean-packages in application.yaml.
 */
@Configuration
public class PctPayerServerConfig {

  @Bean
  public OpenTelemetry openTelemetry() {
    return GlobalOpenTelemetry.get();
  }


  @Bean
  public SubscriptionNotificationInterceptor subscriptionNotificationInterceptor(
          SubscriptionTopicDispatcher dispatcher, SearchParamMatcher searchParamMatcher, FhirContext fhirContext, OpenTelemetry openTelemetry) {
    return new SubscriptionNotificationInterceptor(dispatcher, searchParamMatcher, fhirContext, openTelemetry);
  }
}
