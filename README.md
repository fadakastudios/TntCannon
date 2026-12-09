# TntCannon

A Paper plugin that turns a fishing rod into an orbital strike. Aim at a block, right-click, and a ring of TNT drops out of the sky onto it.

Built and tested on **Paper 1.21.11** with **Java 21**.

## How it works

- Hold a fishing rod and right-click at any block up to 100 blocks away
- 9 primed TNT spawn 30 blocks above the target (one in the centre and a ring of 8 around it)
- The TNT falls and goes off about 4 seconds after firing
- Right-clicking with the rod fires the cannon instead of casting

## Installation

1. Download the latest `.jar` from the Releases page (or build it yourself, see below)
2. Drop it into your server's `plugins` folder
3. Restart the server

## Building from source

```
git clone https://github.com/fadakastudios/TntCannon.git
cd TntCannon
./gradlew build
```

The plugin jar ends up in `build/libs/`.

To start a local test server with the plugin already loaded:

```
./gradlew runServer
```

## Roadmap

- [ ] Permission node so only certain ranks can fire
- [ ] Cooldown between shots
- [ ] `config.yml` for range, height, ring size and fuse time
- [ ] Custom named rod so normal fishing rods still fish

## Contact

Need a custom plugin or server setup? Reach out to **Fadaka Studios**.