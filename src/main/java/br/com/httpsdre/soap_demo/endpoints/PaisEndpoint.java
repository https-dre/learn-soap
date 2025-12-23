package br.com.httpsdre.soap_demo.endpoints;

import br.com.httpsdre.soap.GetPaisRequest;
import br.com.httpsdre.soap.GetPaisResponse;
import br.com.httpsdre.soap.Pais;

import org.springframework.ws.server.endpoint.annotation.Endpoint;
import org.springframework.ws.server.endpoint.annotation.PayloadRoot;
import org.springframework.ws.server.endpoint.annotation.RequestPayload;
import org.springframework.ws.server.endpoint.annotation.ResponsePayload;

@Endpoint
public class PaisEndpoint {
  private static final String NAMESPACE_URI = "http://httpsdre.com.br/soap";

  //
  @PayloadRoot(namespace = NAMESPACE_URI, localPart = "getPaisRequest")
  @ResponsePayload
  public GetPaisResponse getPais(@RequestPayload GetPaisRequest request) {
    GetPaisResponse response = new GetPaisResponse();
    Pais pais = new Pais();

    if(request.getNome().equalsIgnoreCase("Brazil")) {
      pais.setNome("Brazil");
      pais.setCapital("Brasília");
      pais.setMoeda("BRL");
    } else {
      pais.setNome("Desconhecido");
      pais.setCapital("N/A");
      pais.setMoeda("N/A");
    }

    response.setPais(pais);
    return response;
  }
}
