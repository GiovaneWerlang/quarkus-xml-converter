package br.gw.nfe.model.imposto;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@XmlAccessorType(XmlAccessType.FIELD)
public class Imposto {

    @XmlElement(name = "ICMS", namespace = "http://www.portalfiscal.inf.br/nfe")
    private ICMS icms;

    @XmlElement(name = "PIS", namespace = "http://www.portalfiscal.inf.br/nfe")
    private PIS pis;

    @XmlElement(name = "COFINS", namespace = "http://www.portalfiscal.inf.br/nfe")
    private COFINS cofins;

}
