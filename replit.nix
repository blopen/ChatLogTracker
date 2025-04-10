{pkgs}: {
  deps = [
    pkgs.pandoc
    pkgs.xterm
    pkgs.xorg.xinit
    pkgs.fluxbox
    pkgs.tigervnc
    pkgs.jdk17
    pkgs.jq
    pkgs.maven
  ];
}
