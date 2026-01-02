package dev.ilpen.tnttag.ArgValidator;

import dev.ilpen.tnttag.Utils;
import org.bukkit.entity.Player;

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
  // can parse ~ style
  POSITION {
    @Override Object parse(String s) { return "Player location not specified"; }
    // s = x, ~x or ~-x, x is a double
  },
  STRING {
    @Override Object parse(String s) {
      return s;
    }
  };

  abstract Object parse(String s);
}
