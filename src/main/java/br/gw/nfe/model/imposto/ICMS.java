package br.gw.nfe.model.imposto;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@XmlAccessorType(XmlAccessType.FIELD)
public class ICMS {

    @XmlElement(name = "ICMS00", namespace = "http://www.portalfiscal.inf.br/nfe")
    private ICMS00 icms00;

}
