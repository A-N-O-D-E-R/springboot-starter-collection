package com.anode.autoconfiguration.biojava;

import static org.assertj.core.api.Assertions.assertThat;

import com.anode.biojava.B2StructureProvider;
import com.anode.biojava.BioJavaProperties;
import com.anode.biojava.TieredStructureCache;
import org.biojava.nbio.structure.align.util.AtomCache;
import org.junit.jupiter.api.Test;
import org.springframework.boot.autoconfigure.AutoConfigurations;
import org.springframework.boot.test.context.runner.ApplicationContextRunner;
import org.springframework.data.redis.core.RedisTemplate;

class BioJavaAutoConfigurationTest {

    private final ApplicationContextRunner runner = new ApplicationContextRunner()
            .withConfiguration(AutoConfigurations.of(BioJavaAutoConfiguration.class));

    @Test
    void defaultsGiveAtomCacheAndInMemoryTieredCache() {
        runner.run(context -> {
            assertThat(context).hasSingleBean(AtomCache.class);
            assertThat(context).hasSingleBean(BioJavaProperties.class);
            assertThat(context).hasSingleBean(TieredStructureCache.class);
            assertThat(context).doesNotHaveBean(RedisTemplate.class);
            assertThat(context).doesNotHaveBean(B2StructureProvider.class);
        });
    }

    @Test
    void b2TierWhenEnabled() {
        runner.withPropertyValues(
                        "biojava.cache.b2.enabled=true",
                        "biojava.cache.b2.bucket=pdb",
                        "biojava.cache.b2.key-id=id",
                        "biojava.cache.b2.application-key=key")
                .run(context -> assertThat(context).hasSingleBean(B2StructureProvider.class));
    }
}
