package br.gw.utils.xml;

public interface XMLConverter {
    <T> T parse(String xml, Class<T> clazz);
}
