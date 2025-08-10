package br.gw.nfe.model;

import br.gw.nfe.model.imposto.Imposto;
import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlAttribute;
import jakarta.xml.bind.annotation.XmlElement;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@XmlAccessorType(XmlAccessType.FIELD)
public class Det {

    @XmlAttribute(name = "nItem")
    private Integer nItem;

    @XmlElement(name = "prod", namespace = "http://www.portalfiscal.inf.br/nfe")
    private Prod prod;

    @XmlElement(name = "imposto", namespace = "http://www.portalfiscal.inf.br/nfe")
    private Imposto imposto;

}
