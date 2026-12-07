package com.rupesh.ems.resources;

import io.prometheus.client.CollectorRegistry;
import io.prometheus.client.exporter.common.TextFormat;
import jakarta.annotation.security.PermitAll;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.Response;
import java.io.IOException;
import java.io.StringWriter;

@Path("/metrics/prometheus")
@PermitAll
public class PrometheusMetricsResource {

  @GET
  @Produces(TextFormat.CONTENT_TYPE_004)
  public Response metrics() throws IOException {
    StringWriter writer = new StringWriter();
    TextFormat.write004(writer, CollectorRegistry.defaultRegistry.metricFamilySamples());
    return Response.ok(writer.toString()).build();
  }
}
