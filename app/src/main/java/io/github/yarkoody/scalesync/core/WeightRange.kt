package io.github.yarkoody.scalesync.core

/**
 * The weights that count as the phone's owner. When set, anything outside it (someone else in
 * the household on the same scale) is dropped before it reaches [WeighInDetector].
 */
data class WeightRange(val minKg: Float, val maxKg: Float) {
    operator fun contains(weightKg: Float): Boolean = weightKg in minKg..maxKg

    companion object {
        /** Reads what the user typed (comma or dot decimals); null if it isn't a usable range. */
        fun parse(min: String, max: String): WeightRange? {
            val lo = min.trim().replace(',', '.').toFloatOrNull() ?: return null
            val hi = max.trim().replace(',', '.').toFloatOrNull() ?: return null
            return if (lo > 0f && lo < hi && hi <= 300f) WeightRange(lo, hi) else null
        }
    }
}
