package br.gw.nfe.model;

import br.gw.utils.xml.LocalDateXmlAdapter;
import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;

import java.time.LocalDate;

import jakarta.xml.bind.annotation.adapters.XmlJavaTypeAdapter;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@XmlAccessorType(XmlAccessType.FIELD)
public class Ide {

    @XmlElement(name = "cUF", namespace = "http://www.portalfiscal.inf.br/nfe")
    private String cUF;

    @XmlElement(name = "cNF", namespace = "http://www.portalfiscal.inf.br/nfe")
    private String cNF;

    @XmlElement(name = "natOp", namespace = "http://www.portalfiscal.inf.br/nfe")
    private String natOp;

    @XmlElement(name = "indPag", namespace = "http://www.portalfiscal.inf.br/nfe")
    private String indPag;

    @XmlElement(name = "mod", namespace = "http://www.portalfiscal.inf.br/nfe")
    private String mod;

    @XmlElement(name = "serie", namespace = "http://www.portalfiscal.inf.br/nfe")
    private String serie;

    @XmlElement(name = "nNF", namespace = "http://www.portalfiscal.inf.br/nfe")
    private String nNF;

    @XmlJavaTypeAdapter(LocalDateXmlAdapter.class)
    @XmlElement(name = "dEmi", namespace = "http://www.portalfiscal.inf.br/nfe")
    private LocalDate dEmi;

    @XmlJavaTypeAdapter(LocalDateXmlAdapter.class)
    @XmlElement(name = "dSaiEnt", namespace = "http://www.portalfiscal.inf.br/nfe")
    private LocalDate dSaiEnt;

    @XmlElement(name = "tpNF", namespace = "http://www.portalfiscal.inf.br/nfe")
    private String tpNF;

    @XmlElement(name = "cMunFG", namespace = "http://www.portalfiscal.inf.br/nfe")
    private String cMunFG;

    @XmlElement(name = "tpImp", namespace = "http://www.portalfiscal.inf.br/nfe")
    private String tpImp;

    @XmlElement(name = "tpEmis", namespace = "http://www.portalfiscal.inf.br/nfe")
    private String tpEmis;

    @XmlElement(name = "cDV", namespace = "http://www.portalfiscal.inf.br/nfe")
    private String cDV;

    @XmlElement(name = "tpAmb", namespace = "http://www.portalfiscal.inf.br/nfe")
    private String tpAmb;

    @XmlElement(name = "finNFe", namespace = "http://www.portalfiscal.inf.br/nfe")
    private String finNFe;

    @XmlElement(name = "procEmi", namespace = "http://www.portalfiscal.inf.br/nfe")
    private String procEmi;

    @XmlElement(name = "verProc", namespace = "http://www.portalfiscal.inf.br/nfe")
    private String verProc;

}
