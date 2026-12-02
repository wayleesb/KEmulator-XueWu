package emulator.ui;

public interface IProperty {
   String getRmsFolderPath();

   String getDefaultFontName();

   int getFontSmallSize();

   int getFontMediumSize();

   int getFontLargeSize();

   void setDefaultFontName(String var1);

   void setFontSmallSize(int var1);

   void getFontMediumSize(int var1);

   void getFontLargeSize(int var1);

   void resetDeviceName();

   void setCustomProperties();

   void updateCustomProperties();

   void saveProperties();

   void loadProperties();

   boolean updateController();
}
