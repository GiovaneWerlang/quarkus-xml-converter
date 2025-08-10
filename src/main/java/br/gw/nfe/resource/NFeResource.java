package br.gw.nfe.resource;

import br.gw.nfe.model.NFe;
import br.gw.utils.json.JsonUtil;
import br.gw.utils.xml.JAXBXMLConverter;
import br.gw.utils.xml.XMLConverter;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;

@Path("/nfe")
public class NFeResource {

    @POST
    @Produces(MediaType.APPLICATION_XML)
    public String parse(String xml) {
        XMLConverter parser = new JAXBXMLConverter();
        NFe nfe = parser.parse(xml, NFe.class);
        return JsonUtil.toJson(nfe);
    }

}
