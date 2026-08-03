package proteintranslation;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class ProteinTranslatorTest {
    @Test
    void should_translate_rna() {
        ProteinTranslator proteinTranslator = new ProteinTranslator();
        var rna = "AUGUUUUCU";

        var aminoAcids = proteinTranslator.translate(rna);

        assertEquals(List.of(AminoAcid.Methionine, AminoAcid.Phenylalanine, AminoAcid.Serine), aminoAcids);
    }

    @Test
    void should_throw_when_invalid_codon() {
        ProteinTranslator proteinTranslator = new ProteinTranslator();
        var rna = "ZZZ";

        assertThrows(IllegalArgumentException.class, () -> proteinTranslator.translate(rna));
    }

    @Test
    void should_stop_decoding_on_stop_codon() {
        ProteinTranslator translator = new ProteinTranslator();
        var rna = "AUGUUUUCUUAAAUG";

        var aminoAcids = translator.translate(rna);

        assertEquals(List.of(AminoAcid.Methionine, AminoAcid.Phenylalanine, AminoAcid.Serine), aminoAcids);
    }
}