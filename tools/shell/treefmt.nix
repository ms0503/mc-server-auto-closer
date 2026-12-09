{ inputs, ... }:
{
  perSystem =
    { lib, pkgs, ... }:
    lib.optionalAttrs (inputs.treefmt-nix ? flakeModule) {
      treefmt = {
        programs = {
          jsonfmt.enable = true;
          mdformat = {
            enable = true;
            plugins =
              ps: with ps; [
                mdformat-gfm
              ];
            settings = {
              end-of-line = "lf";
              number = true;
              wrap = 80;
            };
          };
          nixfmt.enable = true;
          shellcheck = {
            enable = true;
            excludes = [
              ".envrc"
            ];
          };
          shfmt = {
            enable = true;
            indent_size = 4;
          };
          taplo.enable = true;
        };
        settings.formatter.jsonfmt =
          let
            jsonfmt = pkgs.callPackage ./jsonfmt.nix { };
          in
          {
            command = lib.getExe jsonfmt;
            options = lib.mkForce [ ];
            package = jsonfmt;
          };
      };
    };
}
