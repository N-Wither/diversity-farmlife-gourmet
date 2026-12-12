# Diversity FarmLife Gourmet

Requires [Diversity Core](https://github.com/n-wither/diversitycore) 0.2.7 or later. KitchenKit 0.1.0 or later is optional and provides a cooking pot that can store plant oil.

Plant oil is available in the FarmLife Gourmet creative tab. In a menu that uses Core's fluid tank interaction, left-click a tank with plant oil on the cursor to pour in 250 mB and get a glass bottle back. Right-click with a glass bottle to bottle 250 mB of plant oil.

## Development

Publish Core to its local project Maven repository with `./gradlew publishMavenJavaPublicationToMavenRepository`. This project looks for that repository in the sibling Core checkout by default. Use `-PcoreMavenRepo=<path>` to specify another repository.

The development build uses the sibling KitchenKit checkout when available. Gradle builds and loads it for development runs. Add `-PwithoutKitchenKit` to test without it.

Run `./gradlew runData` to regenerate the item model and translations, then run `./gradlew build`.
