package br.gw.nfe.model;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@XmlAccessorType(XmlAccessType.FIELD)
public class EnderEmit {

    @XmlElement(name = "xLgr", namespace = "http://www.portalfiscal.inf.br/nfe")
    private String xLgr;

    @XmlElement(name = "nro", namespace = "http://www.portalfiscal.inf.br/nfe")
    private String nro;

    @XmlElement(name = "xCpl", namespace = "http://www.portalfiscal.inf.br/nfe")
    private String xCpl;

    @XmlElement(name = "xBairro", namespace = "http://www.portalfiscal.inf.br/nfe")
    private String xBairro;

    @XmlElement(name = "cMun", namespace = "http://www.portalfiscal.inf.br/nfe")
    private String cMun;

    @XmlElement(name = "xMun", namespace = "http://www.portalfiscal.inf.br/nfe")
    private String xMun;

    @XmlElement(name = "UF", namespace = "http://www.portalfiscal.inf.br/nfe")
    private String uf;

    @XmlElement(name = "CEP", namespace = "http://www.portalfiscal.inf.br/nfe")
    private String cep;

    @XmlElement(name = "cPais", namespace = "http://www.portalfiscal.inf.br/nfe")
    private String cPais;

    @XmlElement(name = "xPais", namespace = "http://www.portalfiscal.inf.br/nfe")
    private String xPais;

    @XmlElement(name = "fone", namespace = "http://www.portalfiscal.inf.br/nfe")
    private String fone;

}
