package com.example.pqc

private const val GROUPS = "x25519,secp256r1"

class NamedGroupsProperty {
    fun configure(groups: String) {
        // Given classical literals, when setting named groups, then report them.
        // {must_match}
        System.setProperty("jdk.tls.namedGroups", "x25519,secp256r1")
        // {must_match}
        java.lang.System.setProperty("jdk.tls.namedGroups", "secp384r1")
        val localGroups = "x25519"
        // {must_match}
        System.setProperty("jdk.tls.namedGroups", localGroups)
        // {must_match}
        System.setProperty("jdk.tls.namedGroups", GROUPS)

        // Given a hybrid group, when setting named groups, then do not report it.
        // {must_not_match}
        System.setProperty("jdk.tls.namedGroups", "X25519MLKEM768,x25519")
        // {must_not_match}
        System.setProperty("jdk.tls.namedGroups", "x25519,SecP256r1mLkEm768")
        // {must_not_match}
        System.setProperty("jdk.tls.namedGroups", "SecP384r1MLKEM1024")

        // Given dynamic values or reads, then do not report them.
        // {must_not_match}
        System.setProperty("jdk.tls.namedGroups", groups)
        // {must_not_match}
        System.setProperty("jdk.tls.namedGroups", config.getGroups())
        // {must_not_match}
        System.setProperty("jdk.tls.namedGroups", "x25519,$groups")
        // {must_not_match}
        System.getProperty("jdk.tls.namedGroups")
    }
}
