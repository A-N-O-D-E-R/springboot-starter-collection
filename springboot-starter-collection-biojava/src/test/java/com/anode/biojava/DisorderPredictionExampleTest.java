package com.anode.biojava;

import org.biojava.nbio.core.sequence.AccessionID;
import org.biojava.nbio.core.sequence.ProteinSequence;
import org.biojava.nbio.ronn.Jronn;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class DisorderPredictionExampleTest {

    @Test
    void predictDisorder() throws Exception {
        ProteinSequence seq = new ProteinSequence(
            "MSTNPKPQRKTKRNTNRRPQDVKFPGGGQIVGGVYLLPRRGPRLGVRATRKTSERSQPRGRRQPIPKARRPEGRTQE" +
            "REQKAIGVKPCPIPNPLLGLDSTRTGHHHHHH"
        );
        seq.setAccession(new AccessionID("test"));

        float[] scores = Jronn.getDisorderScores(seq);

        assertThat(scores).isNotNull();
        assertThat(scores.length).isEqualTo(seq.getLength());
        for (float score : scores) {
            assertThat(score).isBetween(0f, 1f);
        }
    }
}
