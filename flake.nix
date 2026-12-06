{
  inputs = {
    flake-compat = {
      flake = false;
      url = "github:NixOS/flake-compat";
    };
    flake-parts = {
      inputs.nixpkgs-lib.follows = "nixpkgs";
      url = "github:hercules-ci/flake-parts";
    };
    nixpkgs.url = "github:NixOS/nixpkgs/nixos-unstable";
    systems = {
      flake = false;
      url = "github:nix-systems/default";
    };
  };
  outputs =
    inputs@{ flake-parts, systems, ... }:
    flake-parts.lib.mkFlake { inherit inputs; } {
      perSystem = { self', pkgs, ... }: {
        devShells.default = pkgs.mkShell {
          JAVA_HOME = pkgs.temurin-bin-25;
          packages = builtins.concatLists [
            (with pkgs; [
              awscli2
              gh
              temurin-bin-25
            ])
            (with self'.packages; [
              publisher
              tester
            ])
          ];
        };
        packages = {
          publisher = pkgs.callPackage ./tools/publisher.nix { };
          tester = pkgs.callPackage ./tools/tester.nix { };
        };
      };
      systems = import systems;
    };
}
# vim: et sw=2
