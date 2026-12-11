package com.seniorenlauncher.util

import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

/** Our fork numbers its releases "<upstream>-jh.<build>" (see FORK.md). */
class UpdateVersionTest {

    @Test fun aNextForkBuildIsNewer() {
        assertTrue(UpdateManager.isNewer("v1.5.0-jh.2", "1.5.0-jh.1"))
    }

    @Test fun aForkBuildOnANewerUpstreamIsNewer() {
        assertTrue(UpdateManager.isNewer("v1.6.0-jh.1", "1.5.0-jh.9"))
    }

    @Test fun theSameBuildIsNotNewer() {
        assertFalse(UpdateManager.isNewer("v1.5.0-jh.1", "1.5.0-jh.1"))
    }

    @Test fun theUpstreamReleaseWeForkedIsNotNewer() {
        assertFalse(UpdateManager.isNewer("v1.5.0", "1.5.0-jh.1"))
    }
}
