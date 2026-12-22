package es.um.dis.tecnomod.huron.utils;

import org.semanticweb.owlapi.model.IRI;

import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.UUID;

public final class MapUuid {

    private MapUuid() {}

    public static UUID fromMap(Map<String, List<IRI>> map) {
        StringBuilder sb = new StringBuilder();

        // TreeMap: las claves siempre se recorren en el mismo orden
        for (Map.Entry<String, List<IRI>> entry : new TreeMap<>(map).entrySet()) {
            append(sb, entry.getKey());

            List<IRI> iris = entry.getValue();
            sb.append(iris.size()).append('#');   // indica dónde termina cada lista

            for (IRI iri : iris) {
                append(sb, iri.toString());
            }
        }

        return UUID.nameUUIDFromBytes(sb.toString().getBytes(StandardCharsets.UTF_8));
    }

    private static void append(StringBuilder sb, String s) {
        sb.append(s.length()).append(':').append(s);
    }
}