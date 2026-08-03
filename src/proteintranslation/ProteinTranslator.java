package proteintranslation;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class ProteinTranslator {

    private final HashMap<String, String> aminoAcidsMapping = new HashMap<String, String>();

    public ProteinTranslator() {
        aminoAcidsMapping.put("AUG", "Methionine");
        aminoAcidsMapping.put("UUU", "Phenylalanine");
        aminoAcidsMapping.put("UUC", "Phenylalanine");
        aminoAcidsMapping.put("UUA", "Leucine");
        aminoAcidsMapping.put("UUG", "Leucine");
        aminoAcidsMapping.put("UCU", "Serine");
        aminoAcidsMapping.put("UCC", "Serine");
        aminoAcidsMapping.put("UCA", "Serine");
        aminoAcidsMapping.put("UCG", "Serine");
        aminoAcidsMapping.put("UAU", "Tyrosine");
        aminoAcidsMapping.put("UAC", "Tyrosine");
        aminoAcidsMapping.put("UGU", "Cysteine");
        aminoAcidsMapping.put("UGC", "Cysteine");
        aminoAcidsMapping.put("UGG", "Tryptophan");
        aminoAcidsMapping.put("UAA", "STOP");
        aminoAcidsMapping.put("UAG", "STOP");
        aminoAcidsMapping.put("UGA", "STOP");
    }

    public List<String> translate(String rna) {
        var codons = extractCodons(rna);
        return codons.stream().map(aminoAcidsMapping::get).toList();
    }

    private List<String> extractCodons(String rna) {
        List<String> codons = new ArrayList<>();
        for (int i = 0; i < rna.length(); i += 3) {
            codons.add(rna.substring(i, i + 3));
        }
        return codons;
    }
}
