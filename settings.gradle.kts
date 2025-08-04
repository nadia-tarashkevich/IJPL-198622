rootProject.name = "GradleStructure"

include(
    ":api",
    ":api:feature-a-impl",
    ":api:feature-a-impl:feature-a-integration-tests"
)