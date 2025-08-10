package br.gw.nfe.model;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@XmlAccessorType(XmlAccessType.FIELD)
public class Prod {

    @XmlElement(name = "cProd", namespace = "http://www.portalfiscal.inf.br/nfe")
    private String cProd;

    @XmlElement(name = "cEAN", namespace = "http://www.portalfiscal.inf.br/nfe")
    private String cEAN;

    @XmlElement(name = "xProd", namespace = "http://www.portalfiscal.inf.br/nfe")
    private String xProd;

    @XmlElement(name = "CFOP", namespace = "http://www.portalfiscal.inf.br/nfe")
    private String cfop;

    @XmlElement(name = "uCom", namespace = "http://www.portalfiscal.inf.br/nfe")
    private String uCom;

    @XmlElement(name = "qCom", namespace = "http://www.portalfiscal.inf.br/nfe")
    private String qCom;

    @XmlElement(name = "vUnCom", namespace = "http://www.portalfiscal.inf.br/nfe")
    private String vUnCom;

    @XmlElement(name = "vProd", namespace = "http://www.portalfiscal.inf.br/nfe")
    private String vProd;

    @XmlElement(name = "cEANTrib", namespace = "http://www.portalfiscal.inf.br/nfe")
    private String cEANTrib;

    @XmlElement(name = "uTrib", namespace = "http://www.portalfiscal.inf.br/nfe")
    private String uTrib;

    @XmlElement(name = "qTrib", namespace = "http://www.portalfiscal.inf.br/nfe")
    private String qTrib;

    @XmlElement(name = "vUnTrib", namespace = "http://www.portalfiscal.inf.br/nfe")
    private String vUnTrib;

}
