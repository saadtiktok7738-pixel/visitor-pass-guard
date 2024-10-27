package com.example.parking.stepup

import com.facesdk.facerecognitionsdk.kit.FaceLimits

/**
 * Resident parking: the numbers that decide what counts as a pass.
 * These are starting points. Tune them on photos from the devices you will really use.
 */
object Policy {
    const val MATCH = 0.82f
    const val LIVENESS = 0.55f
    const val COOLDOWN_SEC = 10
    const val MAX_FAILS = 3
    const val FRAME_GAP_MS = 600L
    const val NOUN = "resident"
    const val ID_LABEL = "flat no."

    val limits = FaceLimits(match = MATCH, liveness = LIVENESS)
}
