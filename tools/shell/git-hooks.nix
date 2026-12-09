{ inputs, ... }:
{
  perSystem =
    { config, lib, ... }:
    lib.optionalAttrs (inputs.git-hooks ? flakeModule) {
      pre-commit = {
        check.enable = true;
        settings = {
          hooks = {
            check-json.enable = true;
            check-toml.enable = true;
            markdownlint = {
              enable = true;
              settings.configuration =
                let
                  disableRules =
                    rules:
                    rules
                    |> builtins.map (rule: {
                      name = rule;
                      value = false;
                    })
                    |> builtins.listToAttrs;
                in
                disableRules [
                  "MD013"
                  "MD024"
                  "MD026"
                  "MD033"
                  "MD040"
                ];
            };
            mdformat.enable = false; # treefmt
            nixfmt.enable = false; # treefmt
            treefmt = {
              enable = true;
              package = config.treefmt.build.wrapper;
            };
          };
          src = ../../.;
        };
      };
    };
}
