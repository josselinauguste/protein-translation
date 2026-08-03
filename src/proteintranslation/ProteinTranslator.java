package proteintranslation;

import org.jspecify.annotations.NonNull;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;


public class ProteinTranslator {

    private final HashMap<String, AminoAcid> aminoAcidsMapping = new HashMap<>();

    public ProteinTranslator() {
        aminoAcidsMapping.put("AUG", AminoAcid.Methionine);
        aminoAcidsMapping.put("UUU", AminoAcid.Phenylalanine);
        aminoAcidsMapping.put("UUC", AminoAcid.Phenylalanine);
        aminoAcidsMapping.put("UUA", AminoAcid.Leucine);
        aminoAcidsMapping.put("UUG", AminoAcid.Leucine);
        aminoAcidsMapping.put("UCU", AminoAcid.Serine);
        aminoAcidsMapping.put("UCC", AminoAcid.Serine);
        aminoAcidsMapping.put("UCA", AminoAcid.Serine);
        aminoAcidsMapping.put("UCG", AminoAcid.Serine);
        aminoAcidsMapping.put("UAU", AminoAcid.Tyrosine);
        aminoAcidsMapping.put("UAC", AminoAcid.Tyrosine);
        aminoAcidsMapping.put("UGU", AminoAcid.Cysteine);
        aminoAcidsMapping.put("UGC", AminoAcid.Cysteine);
        aminoAcidsMapping.put("UGG", AminoAcid.Tryptophan);
        aminoAcidsMapping.put("UAA", null);
        aminoAcidsMapping.put("UAG", null);
        aminoAcidsMapping.put("UGA", null);
    }

    public List<@NonNull AminoAcid> translate(String rna) {
        var codons = extractCodons(rna);
        var aminoAcids = new ArrayList<AminoAcid>();
        for (String codon : codons) {
            var aminoAcid = mapAminoAcid(codon);
            if (aminoAcid == null) {
                return aminoAcids;
            }
            aminoAcids.add(aminoAcid);
        }
        return aminoAcids;
    }

    private AminoAcid mapAminoAcid(String codon) {
        AminoAcid aminoAcid = aminoAcidsMapping.get(codon);
        if (!aminoAcidsMapping.containsKey(codon)) {
            throw new IllegalArgumentException("Invalid codon");
        }
        return aminoAcid;
    }

    private List<String> extractCodons(String rna) {
        List<String> codons = new ArrayList<>();
        for (int i = 0; i < rna.length(); i += 3) {
            codons.add(rna.substring(i, i + 3));
        }
        return codons;
    }
}
