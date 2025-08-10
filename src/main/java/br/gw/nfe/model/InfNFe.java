package br.gw.nfe.model;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlAttribute;
import jakarta.xml.bind.annotation.XmlElement;

import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@XmlAccessorType(XmlAccessType.FIELD)
public class InfNFe {

    @XmlAttribute(name = "Id")
    private String id;

    @XmlAttribute(name = "versao")
    private String versao;

    @XmlElement(name = "ide", namespace = "http://www.portalfiscal.inf.br/nfe")
    private Ide ide;

    @XmlElement(name = "emit", namespace = "http://www.portalfiscal.inf.br/nfe")
    private Emit emit;

    @XmlElement(name = "det", namespace = "http://www.portalfiscal.inf.br/nfe")
    private List<Det> dets;

}
