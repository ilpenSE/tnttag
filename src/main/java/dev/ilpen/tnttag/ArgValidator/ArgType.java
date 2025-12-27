package dev.ilpen.tnttag.ArgValidator;

public enum ArgType {
  INT {
    @Override Object parse(String s) {
      return Integer.parseInt(s);
    }
  },
  DOUBLE {
    @Override Object parse(String s) {
      return Double.parseDouble(s);
    }
  },
  STRING {
    @Override Object parse(String s) {
      return s;
    }
  };

  abstract Object parse(String s);
}
