{
  imports = [
    ./git-hooks.nix
    ./treefmt.nix
  ];
  perSystem =
    {
      config,
      lib,
      pkgs,
      self',
      ...
    }:
    {
      devShells.default = pkgs.mkShell {
        JAVA_HOME = pkgs.temurin-bin-25;
        packages = builtins.concatLists [
          config.pre-commit.settings.enabledPackages
          (config.treefmt.build.programs |> lib.attrValues)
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
        shellHook = ''
          ${config.pre-commit.shellHook}
        '';
      };
    };
}
