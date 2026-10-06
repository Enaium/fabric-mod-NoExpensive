package cn.enaium.noexpensive

import cn.enaium.noexpensive.config.NoExpensiveConfig

/**
 * @author Enaium
 */
fun initializer() {
    // The built-in compatibilities are the default value of the conf, so a reset restores them.
    NoExpensiveConfig.compatibility = NoExpensiveConfig.compatibility.copy(
        defaultValue = mutableMapOf(
            "16" to mutableListOf("17", "18"),
            "17" to mutableListOf("18", "16"),
            "18" to mutableListOf("16", "17"),
            "0" to mutableListOf("5", "3", "1"),
            "5" to mutableListOf("3", "1", "0"),
            "3" to mutableListOf("1", "0", "5"),
            "1" to mutableListOf("0", "5", "3")
        )
    )
}
