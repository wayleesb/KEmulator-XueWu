package com.sprintpcs.media;

import javax.microedition.media.PlayerImpl;

public class DualTone {
   byte[] __f_a_1be31765b9ea;
   int __f_a_a83dd0ccbffe;
   int __f_b_a83dd0ccbffe;

   public DualTone(int[] var1, int[] var2, int[] var3, int var4, int var5) {
      if (this.__f_b_a83dd0ccbffe < 0) {
         throw new IllegalArgumentException("DualTone constructor: negative vibration");
      } else if (var1.length == var2.length && var1.length == var3.length) {
         for(int var6 = 0; var6 < var1.length; ++var6) {
            if (var1[var6] < 0 || var2[var6] < 0 || var3[var6] < 0) {
               throw new IllegalArgumentException("DualTone constructor: negative arguments");
            }
         }

         this.__f_a_a83dd0ccbffe = var4;
         this.__f_b_a83dd0ccbffe = var5;
         this.__f_a_1be31765b9ea = new byte[6 + 4 * var1.length];
         this.__f_a_1be31765b9ea[0] = -2;
         this.__f_a_1be31765b9ea[1] = 1;
         this.__f_a_1be31765b9ea[2] = -3;
         this.__f_a_1be31765b9ea[3] = 60;
         this.__f_a_1be31765b9ea[4] = -4;
         this.__f_a_1be31765b9ea[5] = 96;

         for(int var10 = 0; var10 < var1.length; ++var10) {
            byte var7 = __m_a_0114b51a7e42(var1[var10]);
            byte var8 = __m_a_0114b51a7e42(var2[var10]);
            int var9;
            if ((var9 = var3[var10] * 96 * 60 / 240000) > 255) {
               var9 = 255;
            }

            this.__f_a_1be31765b9ea[6 + 4 * var10] = var7;
            this.__f_a_1be31765b9ea[7 + 4 * var10] = (byte)var9;
            this.__f_a_1be31765b9ea[8 + 4 * var10] = var8;
            this.__f_a_1be31765b9ea[9 + 4 * var10] = (byte)var9;
         }
      } else {
         throw new IllegalArgumentException("DualTone arrays and duration must have the same length");
      }
   }

   public DualTone(int var1, int var2, int var3, int var4, int var5) {
      if (var5 >= 0 && var1 >= 0 && var2 >= 0 && var3 >= 0) {
         this.__f_a_a83dd0ccbffe = var4;
         this.__f_b_a83dd0ccbffe = var5;
         this.__f_a_1be31765b9ea = new byte[10];
         this.__f_a_1be31765b9ea[0] = -2;
         this.__f_a_1be31765b9ea[1] = 1;
         this.__f_a_1be31765b9ea[2] = -3;
         this.__f_a_1be31765b9ea[3] = 60;
         this.__f_a_1be31765b9ea[4] = -4;
         this.__f_a_1be31765b9ea[5] = 96;
         int var6;
         if ((var6 = var3 * 96 * 60 / 240000) > 255) {
            var6 = 255;
         }

         this.__f_a_1be31765b9ea[6] = __m_a_0114b51a7e42(var1);
         this.__f_a_1be31765b9ea[7] = (byte)var6;
         this.__f_a_1be31765b9ea[8] = __m_a_0114b51a7e42(var2);
         this.__f_a_1be31765b9ea[9] = (byte)var6;
      } else {
         throw new IllegalArgumentException("DualTone constructor: negative vibration");
      }
   }

   private static byte __m_a_0114b51a7e42(int var0) {
      if (var0 < 0) {
         return -1;
      } else if (var0 > 0 && var0 <= 9) {
         return 2;
      } else if (var0 == 10) {
         return 3;
      } else if (var0 == 11) {
         return 5;
      } else if (var0 == 12) {
         return 7;
      } else if (var0 == 13) {
         return 8;
      } else if (var0 == 14) {
         return 9;
      } else if (var0 == 15) {
         return 11;
      } else if (var0 == 16) {
         return 12;
      } else if (var0 == 17) {
         return 13;
      } else if (var0 == 18) {
         return 14;
      } else if (var0 == 19) {
         return 15;
      } else if (var0 == 20 || var0 == 21) {
         return 16;
      } else if (var0 == 22) {
         return 17;
      } else if (var0 == 23) {
         return 18;
      } else if (var0 == 24 || var0 == 25) {
         return 19;
      } else if (var0 == 26) {
         return 20;
      } else if (var0 == 27 || var0 == 28) {
         return 21;
      } else if (var0 == 29) {
         return 22;
      } else if (var0 == 30 || var0 == 31) {
         return 23;
      } else if (var0 == 32 || var0 == 33) {
         return 24;
      } else if (var0 == 34 || var0 == 35) {
         return 25;
      } else if (var0 == 36 || var0 == 37) {
         return 26;
      } else if (var0 == 38 || var0 == 39) {
         return 27;
      } else if (var0 >= 40 && var0 <= 42) {
         return 28;
      } else if (var0 >= 43 && var0 <= 44) {
         return 29;
      } else if (var0 >= 45 && var0 <= 47) {
         return 30;
      } else if (var0 >= 48 && var0 <= 50) {
         return 31;
      } else if (var0 >= 51 && var0 <= 53) {
         return 32;
      } else if (var0 >= 54 && var0 <= 56) {
         return 33;
      } else if (var0 >= 57 && var0 <= 59) {
         return 34;
      } else if (var0 >= 60 && var0 <= 63) {
         return 35;
      } else if (var0 >= 64 && var0 <= 67) {
         return 36;
      } else if (var0 >= 68 && var0 <= 71) {
         return 37;
      } else if (var0 >= 72 && var0 <= 75) {
         return 38;
      } else if (var0 >= 76 && var0 <= 79) {
         return 39;
      } else if (var0 >= 80 && var0 <= 84) {
         return 40;
      } else if (var0 >= 85 && var0 <= 89) {
         return 41;
      } else if (var0 >= 90 && var0 <= 95) {
         return 42;
      } else if (var0 >= 96 && var0 <= 100) {
         return 43;
      } else if (var0 >= 101 && var0 <= 106) {
         return 44;
      } else if (var0 >= 107 && var0 <= 113) {
         return 45;
      } else if (var0 >= 114 && var0 <= 119) {
         return 46;
      } else if (var0 >= 120 && var0 <= 126) {
         return 47;
      } else if (var0 >= 127 && var0 <= 134) {
         return 48;
      } else if (var0 >= 135 && var0 <= 142) {
         return 49;
      } else if (var0 >= 143 && var0 <= 150) {
         return 50;
      } else if (var0 >= 151 && var0 <= 159) {
         return 51;
      } else if (var0 >= 160 && var0 <= 169) {
         return 52;
      } else if (var0 >= 170 && var0 <= 179) {
         return 53;
      } else if (var0 >= 180 && var0 <= 190) {
         return 54;
      } else if (var0 >= 191 && var0 <= 201) {
         return 55;
      } else if (var0 >= 202 && var0 <= 213) {
         return 56;
      } else if (var0 >= 214 && var0 <= 226) {
         return 57;
      } else if (var0 >= 227 && var0 <= 239) {
         return 58;
      } else if (var0 >= 240 && var0 <= 253) {
         return 59;
      } else if (var0 >= 254 && var0 <= 269) {
         return 60;
      } else if (var0 >= 270 && var0 <= 284) {
         return 61;
      } else if (var0 >= 285 && var0 <= 301) {
         return 62;
      } else if (var0 >= 302 && var0 <= 319) {
         return 63;
      } else if (var0 >= 320 && var0 <= 338) {
         return 64;
      } else if (var0 >= 339 && var0 <= 359) {
         return 65;
      } else if (var0 >= 360 && var0 <= 380) {
         return 66;
      } else if (var0 >= 381 && var0 <= 403) {
         return 67;
      } else if (var0 >= 404 && var0 <= 427) {
         return 68;
      } else if (var0 >= 428 && var0 <= 452) {
         return 69;
      } else if (var0 >= 453 && var0 <= 479) {
         return 70;
      } else if (var0 >= 480 && var0 <= 507) {
         return 71;
      } else if (var0 >= 508 && var0 <= 538) {
         return 72;
      } else if (var0 >= 539 && var0 <= 569) {
         return 73;
      } else if (var0 >= 570 && var0 <= 603) {
         return 74;
      } else if (var0 >= 604 && var0 <= 639) {
         return 75;
      } else if (var0 >= 639 && var0 <= 677) {
         return 76;
      } else if (var0 >= 678 && var0 <= 718) {
         return 77;
      } else if (var0 >= 719 && var0 <= 760) {
         return 78;
      } else if (var0 >= 761 && var0 <= 806) {
         return 79;
      } else if (var0 >= 807 && var0 <= 854) {
         return 80;
      } else if (var0 >= 855 && var0 <= 904) {
         return 81;
      } else if (var0 >= 905 && var0 <= 958) {
         return 82;
      } else if (var0 >= 959 && var0 <= 1015) {
         return 83;
      } else if (var0 >= 1016 && var0 <= 1076) {
         return 84;
      } else if (var0 >= 1077 && var0 <= 1139) {
         return 85;
      } else if (var0 >= 1140 && var0 <= 1207) {
         return 86;
      } else if (var0 >= 1208 && var0 <= 1279) {
         return 87;
      } else if (var0 >= 1280 && var0 <= 1355) {
         return 88;
      } else if (var0 >= 1356 && var0 <= 1436) {
         return 89;
      } else if (var0 >= 1437 && var0 <= 1521) {
         return 90;
      } else if (var0 >= 1522 && var0 <= 1612) {
         return 91;
      } else if (var0 >= 1613 && var0 <= 1709) {
         return 92;
      } else if (var0 >= 1710 && var0 <= 1809) {
         return 93;
      } else if (var0 >= 1810 && var0 <= 1917) {
         return 94;
      } else if (var0 >= 1918 && var0 <= 2031) {
         return 95;
      } else if (var0 >= 2032 && var0 <= 2152) {
         return 96;
      } else if (var0 >= 2153 && var0 <= 2279) {
         return 97;
      } else if (var0 >= 2280 && var0 <= 2415) {
         return 98;
      } else if (var0 >= 2416 && var0 <= 2559) {
         return 99;
      } else if (var0 >= 2560 && var0 <= 2711) {
         return 100;
      } else if (var0 >= 2712 && var0 <= 2872) {
         return 101;
      } else if (var0 >= 2873 && var0 <= 3043) {
         return 102;
      } else if (var0 >= 3044 && var0 <= 3224) {
         return 103;
      } else if (var0 >= 3225 && var0 <= 3416) {
         return 104;
      } else if (var0 >= 3417 && var0 <= 3619) {
         return 105;
      } else if (var0 >= 3620 && var0 <= 3834) {
         return 106;
      } else if (var0 >= 3835 && var0 <= 4062) {
         return 107;
      } else if (var0 >= 4063 && var0 <= 4304) {
         return 108;
      } else if (var0 >= 4305 && var0 <= 4559) {
         return 109;
      } else if (var0 >= 4560 && var0 <= 4831) {
         return 110;
      } else if (var0 >= 4832 && var0 <= 5118) {
         return 111;
      } else if (var0 >= 5119 && var0 <= 5422) {
         return 112;
      } else if (var0 >= 5423 && var0 <= 5745) {
         return 113;
      } else if (var0 >= 5746 && var0 <= 6086) {
         return 114;
      } else if (var0 >= 6087 && var0 <= 6448) {
         return 115;
      } else if (var0 >= 6449 && var0 <= 6832) {
         return 116;
      } else if (var0 >= 6833 && var0 <= 7238) {
         return 117;
      } else if (var0 >= 7239 && var0 <= 7668) {
         return 118;
      } else if (var0 >= 7669 && var0 <= 8124) {
         return 119;
      } else if (var0 >= 8125 && var0 <= 8608) {
         return 120;
      } else if (var0 >= 8609 && var0 <= 9119) {
         return 121;
      } else if (var0 >= 9120 && var0 <= 9662) {
         return 122;
      } else if (var0 >= 9663 && var0 <= 10236) {
         return 123;
      } else if (var0 >= 10237 && var0 <= 10846) {
         return 124;
      } else if (var0 >= 10847 && var0 <= 11490) {
         return 125;
      } else {
         return var0 >= 11490 && var0 <= 12173 ? 126 : (byte)(var0 >= 12174 && var0 <= 20000 ? 127 : 2);
      }
   }

   public int getState() {
      int var1 = -1;
      javax.microedition.media.Player var2 = null;
      if (Player.__f_a_66535ce0099f == this) {
         var2 = Player.__f_c_2f4f68a3dd99;
      }

      if (var2 != null && var2 instanceof PlayerImpl) {
         var1 = ((PlayerImpl)var2).getState();
      }

      return var1;
   }
}
