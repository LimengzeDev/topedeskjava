package androidx.exifinterface.media;

import android.content.res.AssetManager;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Bitmap.Config;
import android.location.Location;
import android.os.Build.VERSION;
import android.system.OsConstants;
import android.util.Log;
import android.util.Pair;
import java.io.BufferedInputStream;
import java.io.ByteArrayInputStream;
import java.io.DataInput;
import java.io.DataInputStream;
import java.io.EOFException;
import java.io.File;
import java.io.FileDescriptor;
import java.io.FileInputStream;
import java.io.FilterOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.text.ParsePosition;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.TimeZone;
import java.util.concurrent.TimeUnit;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.zip.CRC32;

public class ExifInterface {
   public static final short ALTITUDE_ABOVE_SEA_LEVEL = 0;
   public static final short ALTITUDE_BELOW_SEA_LEVEL = 1;
   static final Charset ASCII;
   public static final int[] BITS_PER_SAMPLE_GREYSCALE_1;
   public static final int[] BITS_PER_SAMPLE_GREYSCALE_2;
   public static final int[] BITS_PER_SAMPLE_RGB;
   static final short BYTE_ALIGN_II = 18761;
   static final short BYTE_ALIGN_MM = 19789;
   public static final int COLOR_SPACE_S_RGB = 1;
   public static final int COLOR_SPACE_UNCALIBRATED = 65535;
   public static final short CONTRAST_HARD = 2;
   public static final short CONTRAST_NORMAL = 0;
   public static final short CONTRAST_SOFT = 1;
   public static final int DATA_DEFLATE_ZIP = 8;
   public static final int DATA_HUFFMAN_COMPRESSED = 2;
   public static final int DATA_JPEG = 6;
   public static final int DATA_JPEG_COMPRESSED = 7;
   public static final int DATA_LOSSY_JPEG = 34892;
   public static final int DATA_PACK_BITS_COMPRESSED = 32773;
   public static final int DATA_UNCOMPRESSED = 1;
   private static final Pattern DATETIME_PRIMARY_FORMAT_PATTERN;
   private static final Pattern DATETIME_SECONDARY_FORMAT_PATTERN;
   private static final int DATETIME_VALUE_STRING_LENGTH = 19;
   private static final boolean DEBUG;
   static final byte[] EXIF_ASCII_PREFIX;
   private static final ExifTag[] EXIF_POINTER_TAGS;
   static final ExifTag[][] EXIF_TAGS;
   public static final short EXPOSURE_MODE_AUTO = 0;
   public static final short EXPOSURE_MODE_AUTO_BRACKET = 2;
   public static final short EXPOSURE_MODE_MANUAL = 1;
   public static final short EXPOSURE_PROGRAM_ACTION = 6;
   public static final short EXPOSURE_PROGRAM_APERTURE_PRIORITY = 3;
   public static final short EXPOSURE_PROGRAM_CREATIVE = 5;
   public static final short EXPOSURE_PROGRAM_LANDSCAPE_MODE = 8;
   public static final short EXPOSURE_PROGRAM_MANUAL = 1;
   public static final short EXPOSURE_PROGRAM_NORMAL = 2;
   public static final short EXPOSURE_PROGRAM_NOT_DEFINED = 0;
   public static final short EXPOSURE_PROGRAM_PORTRAIT_MODE = 7;
   public static final short EXPOSURE_PROGRAM_SHUTTER_PRIORITY = 4;
   public static final short FILE_SOURCE_DSC = 3;
   public static final short FILE_SOURCE_OTHER = 0;
   public static final short FILE_SOURCE_REFLEX_SCANNER = 2;
   public static final short FILE_SOURCE_TRANSPARENT_SCANNER = 1;
   public static final short FLAG_FLASH_FIRED = 1;
   public static final short FLAG_FLASH_MODE_AUTO = 24;
   public static final short FLAG_FLASH_MODE_COMPULSORY_FIRING = 8;
   public static final short FLAG_FLASH_MODE_COMPULSORY_SUPPRESSION = 16;
   public static final short FLAG_FLASH_NO_FLASH_FUNCTION = 32;
   public static final short FLAG_FLASH_RED_EYE_SUPPORTED = 64;
   public static final short FLAG_FLASH_RETURN_LIGHT_DETECTED = 6;
   public static final short FLAG_FLASH_RETURN_LIGHT_NOT_DETECTED = 4;
   private static final List<Integer> FLIPPED_ROTATION_ORDER;
   public static final short FORMAT_CHUNKY = 1;
   public static final short FORMAT_PLANAR = 2;
   public static final short GAIN_CONTROL_HIGH_GAIN_DOWN = 4;
   public static final short GAIN_CONTROL_HIGH_GAIN_UP = 2;
   public static final short GAIN_CONTROL_LOW_GAIN_DOWN = 3;
   public static final short GAIN_CONTROL_LOW_GAIN_UP = 1;
   public static final short GAIN_CONTROL_NONE = 0;
   public static final String GPS_DIRECTION_MAGNETIC = "M";
   public static final String GPS_DIRECTION_TRUE = "T";
   public static final String GPS_DISTANCE_KILOMETERS = "K";
   public static final String GPS_DISTANCE_MILES = "M";
   public static final String GPS_DISTANCE_NAUTICAL_MILES = "N";
   public static final String GPS_MEASUREMENT_2D = "2";
   public static final String GPS_MEASUREMENT_3D = "3";
   public static final short GPS_MEASUREMENT_DIFFERENTIAL_CORRECTED = 1;
   public static final String GPS_MEASUREMENT_INTERRUPTED = "V";
   public static final String GPS_MEASUREMENT_IN_PROGRESS = "A";
   public static final short GPS_MEASUREMENT_NO_DIFFERENTIAL = 0;
   public static final String GPS_SPEED_KILOMETERS_PER_HOUR = "K";
   public static final String GPS_SPEED_KNOTS = "N";
   public static final String GPS_SPEED_MILES_PER_HOUR = "M";
   private static final Pattern GPS_TIMESTAMP_PATTERN;
   private static final byte[] HEIF_BRAND_HEIC;
   private static final byte[] HEIF_BRAND_MIF1;
   private static final byte[] HEIF_TYPE_FTYP;
   static final byte[] IDENTIFIER_EXIF_APP1;
   private static final byte[] IDENTIFIER_XMP_APP1;
   private static final ExifTag[] IFD_EXIF_TAGS;
   private static final int IFD_FORMAT_BYTE = 1;
   static final int[] IFD_FORMAT_BYTES_PER_FORMAT;
   private static final int IFD_FORMAT_DOUBLE = 12;
   private static final int IFD_FORMAT_IFD = 13;
   static final String[] IFD_FORMAT_NAMES;
   private static final int IFD_FORMAT_SBYTE = 6;
   private static final int IFD_FORMAT_SINGLE = 11;
   private static final int IFD_FORMAT_SLONG = 9;
   private static final int IFD_FORMAT_SRATIONAL = 10;
   private static final int IFD_FORMAT_SSHORT = 8;
   private static final int IFD_FORMAT_STRING = 2;
   private static final int IFD_FORMAT_ULONG = 4;
   private static final int IFD_FORMAT_UNDEFINED = 7;
   private static final int IFD_FORMAT_URATIONAL = 5;
   private static final int IFD_FORMAT_USHORT = 3;
   private static final ExifTag[] IFD_GPS_TAGS;
   private static final ExifTag[] IFD_INTEROPERABILITY_TAGS;
   private static final int IFD_OFFSET = 8;
   private static final ExifTag[] IFD_THUMBNAIL_TAGS;
   private static final ExifTag[] IFD_TIFF_TAGS;
   private static final int IFD_TYPE_EXIF = 1;
   private static final int IFD_TYPE_GPS = 2;
   private static final int IFD_TYPE_INTEROPERABILITY = 3;
   private static final int IFD_TYPE_ORF_CAMERA_SETTINGS = 7;
   private static final int IFD_TYPE_ORF_IMAGE_PROCESSING = 8;
   private static final int IFD_TYPE_ORF_MAKER_NOTE = 6;
   private static final int IFD_TYPE_PEF = 9;
   static final int IFD_TYPE_PREVIEW = 5;
   static final int IFD_TYPE_PRIMARY = 0;
   static final int IFD_TYPE_THUMBNAIL = 4;
   static final int IMAGE_TYPE_ARW = 1;
   static final int IMAGE_TYPE_CR2 = 2;
   static final int IMAGE_TYPE_DNG = 3;
   static final int IMAGE_TYPE_HEIF = 12;
   static final int IMAGE_TYPE_JPEG = 4;
   static final int IMAGE_TYPE_NEF = 5;
   static final int IMAGE_TYPE_NRW = 6;
   static final int IMAGE_TYPE_ORF = 7;
   static final int IMAGE_TYPE_PEF = 8;
   static final int IMAGE_TYPE_PNG = 13;
   static final int IMAGE_TYPE_RAF = 9;
   static final int IMAGE_TYPE_RW2 = 10;
   static final int IMAGE_TYPE_SRW = 11;
   static final int IMAGE_TYPE_UNKNOWN = 0;
   static final int IMAGE_TYPE_WEBP = 14;
   static final byte[] JPEG_SIGNATURE;
   public static final String LATITUDE_NORTH = "N";
   public static final String LATITUDE_SOUTH = "S";
   public static final short LIGHT_SOURCE_CLOUDY_WEATHER = 10;
   public static final short LIGHT_SOURCE_COOL_WHITE_FLUORESCENT = 14;
   public static final short LIGHT_SOURCE_D50 = 23;
   public static final short LIGHT_SOURCE_D55 = 20;
   public static final short LIGHT_SOURCE_D65 = 21;
   public static final short LIGHT_SOURCE_D75 = 22;
   public static final short LIGHT_SOURCE_DAYLIGHT = 1;
   public static final short LIGHT_SOURCE_DAYLIGHT_FLUORESCENT = 12;
   public static final short LIGHT_SOURCE_DAY_WHITE_FLUORESCENT = 13;
   public static final short LIGHT_SOURCE_FINE_WEATHER = 9;
   public static final short LIGHT_SOURCE_FLASH = 4;
   public static final short LIGHT_SOURCE_FLUORESCENT = 2;
   public static final short LIGHT_SOURCE_ISO_STUDIO_TUNGSTEN = 24;
   public static final short LIGHT_SOURCE_OTHER = 255;
   public static final short LIGHT_SOURCE_SHADE = 11;
   public static final short LIGHT_SOURCE_STANDARD_LIGHT_A = 17;
   public static final short LIGHT_SOURCE_STANDARD_LIGHT_B = 18;
   public static final short LIGHT_SOURCE_STANDARD_LIGHT_C = 19;
   public static final short LIGHT_SOURCE_TUNGSTEN = 3;
   public static final short LIGHT_SOURCE_UNKNOWN = 0;
   public static final short LIGHT_SOURCE_WARM_WHITE_FLUORESCENT = 16;
   public static final short LIGHT_SOURCE_WHITE_FLUORESCENT = 15;
   public static final String LONGITUDE_EAST = "E";
   public static final String LONGITUDE_WEST = "W";
   static final byte MARKER = -1;
   static final byte MARKER_APP1 = -31;
   private static final byte MARKER_COM = -2;
   static final byte MARKER_EOI = -39;
   private static final byte MARKER_SOF0 = -64;
   private static final byte MARKER_SOF1 = -63;
   private static final byte MARKER_SOF10 = -54;
   private static final byte MARKER_SOF11 = -53;
   private static final byte MARKER_SOF13 = -51;
   private static final byte MARKER_SOF14 = -50;
   private static final byte MARKER_SOF15 = -49;
   private static final byte MARKER_SOF2 = -62;
   private static final byte MARKER_SOF3 = -61;
   private static final byte MARKER_SOF5 = -59;
   private static final byte MARKER_SOF6 = -58;
   private static final byte MARKER_SOF7 = -57;
   private static final byte MARKER_SOF9 = -55;
   private static final byte MARKER_SOI = -40;
   private static final byte MARKER_SOS = -38;
   private static final int MAX_THUMBNAIL_SIZE = 512;
   public static final short METERING_MODE_AVERAGE = 1;
   public static final short METERING_MODE_CENTER_WEIGHT_AVERAGE = 2;
   public static final short METERING_MODE_MULTI_SPOT = 4;
   public static final short METERING_MODE_OTHER = 255;
   public static final short METERING_MODE_PARTIAL = 6;
   public static final short METERING_MODE_PATTERN = 5;
   public static final short METERING_MODE_SPOT = 3;
   public static final short METERING_MODE_UNKNOWN = 0;
   private static final Pattern NON_ZERO_TIME_PATTERN;
   private static final ExifTag[] ORF_CAMERA_SETTINGS_TAGS;
   private static final ExifTag[] ORF_IMAGE_PROCESSING_TAGS;
   private static final byte[] ORF_MAKER_NOTE_HEADER_1;
   private static final int ORF_MAKER_NOTE_HEADER_1_SIZE = 8;
   private static final byte[] ORF_MAKER_NOTE_HEADER_2;
   private static final int ORF_MAKER_NOTE_HEADER_2_SIZE = 12;
   private static final ExifTag[] ORF_MAKER_NOTE_TAGS;
   private static final short ORF_SIGNATURE_1 = 20306;
   private static final short ORF_SIGNATURE_2 = 21330;
   public static final int ORIENTATION_FLIP_HORIZONTAL = 2;
   public static final int ORIENTATION_FLIP_VERTICAL = 4;
   public static final int ORIENTATION_NORMAL = 1;
   public static final int ORIENTATION_ROTATE_180 = 3;
   public static final int ORIENTATION_ROTATE_270 = 8;
   public static final int ORIENTATION_ROTATE_90 = 6;
   public static final int ORIENTATION_TRANSPOSE = 5;
   public static final int ORIENTATION_TRANSVERSE = 7;
   public static final int ORIENTATION_UNDEFINED = 0;
   public static final int ORIGINAL_RESOLUTION_IMAGE = 0;
   private static final int PEF_MAKER_NOTE_SKIP_SIZE = 6;
   private static final String PEF_SIGNATURE = "PENTAX";
   private static final ExifTag[] PEF_TAGS;
   public static final int PHOTOMETRIC_INTERPRETATION_BLACK_IS_ZERO = 1;
   public static final int PHOTOMETRIC_INTERPRETATION_RGB = 2;
   public static final int PHOTOMETRIC_INTERPRETATION_WHITE_IS_ZERO = 0;
   public static final int PHOTOMETRIC_INTERPRETATION_YCBCR = 6;
   private static final int PNG_CHUNK_CRC_BYTE_LENGTH = 4;
   private static final int PNG_CHUNK_TYPE_BYTE_LENGTH = 4;
   private static final byte[] PNG_CHUNK_TYPE_EXIF;
   private static final byte[] PNG_CHUNK_TYPE_IEND;
   private static final byte[] PNG_CHUNK_TYPE_IHDR;
   private static final byte[] PNG_SIGNATURE;
   private static final int RAF_OFFSET_TO_JPEG_IMAGE_OFFSET = 84;
   private static final String RAF_SIGNATURE = "FUJIFILMCCD-RAW";
   public static final int REDUCED_RESOLUTION_IMAGE = 1;
   public static final short RENDERED_PROCESS_CUSTOM = 1;
   public static final short RENDERED_PROCESS_NORMAL = 0;
   public static final short RESOLUTION_UNIT_CENTIMETERS = 3;
   public static final short RESOLUTION_UNIT_INCHES = 2;
   private static final List<Integer> ROTATION_ORDER;
   private static final short RW2_SIGNATURE = 85;
   public static final short SATURATION_HIGH = 0;
   public static final short SATURATION_LOW = 0;
   public static final short SATURATION_NORMAL = 0;
   public static final short SCENE_CAPTURE_TYPE_LANDSCAPE = 1;
   public static final short SCENE_CAPTURE_TYPE_NIGHT = 3;
   public static final short SCENE_CAPTURE_TYPE_PORTRAIT = 2;
   public static final short SCENE_CAPTURE_TYPE_STANDARD = 0;
   public static final short SCENE_TYPE_DIRECTLY_PHOTOGRAPHED = 1;
   public static final short SENSITIVITY_TYPE_ISO_SPEED = 3;
   public static final short SENSITIVITY_TYPE_REI = 2;
   public static final short SENSITIVITY_TYPE_REI_AND_ISO = 6;
   public static final short SENSITIVITY_TYPE_SOS = 1;
   public static final short SENSITIVITY_TYPE_SOS_AND_ISO = 5;
   public static final short SENSITIVITY_TYPE_SOS_AND_REI = 4;
   public static final short SENSITIVITY_TYPE_SOS_AND_REI_AND_ISO = 7;
   public static final short SENSITIVITY_TYPE_UNKNOWN = 0;
   public static final short SENSOR_TYPE_COLOR_SEQUENTIAL = 5;
   public static final short SENSOR_TYPE_COLOR_SEQUENTIAL_LINEAR = 8;
   public static final short SENSOR_TYPE_NOT_DEFINED = 1;
   public static final short SENSOR_TYPE_ONE_CHIP = 2;
   public static final short SENSOR_TYPE_THREE_CHIP = 4;
   public static final short SENSOR_TYPE_TRILINEAR = 7;
   public static final short SENSOR_TYPE_TWO_CHIP = 3;
   public static final short SHARPNESS_HARD = 2;
   public static final short SHARPNESS_NORMAL = 0;
   public static final short SHARPNESS_SOFT = 1;
   private static final int SIGNATURE_CHECK_SIZE = 5000;
   private static final int SKIP_BUFFER_SIZE = 8192;
   static final byte START_CODE = 42;
   public static final int STREAM_TYPE_EXIF_DATA_ONLY = 1;
   public static final int STREAM_TYPE_FULL_IMAGE_DATA = 0;
   public static final short SUBJECT_DISTANCE_RANGE_CLOSE_VIEW = 2;
   public static final short SUBJECT_DISTANCE_RANGE_DISTANT_VIEW = 3;
   public static final short SUBJECT_DISTANCE_RANGE_MACRO = 1;
   public static final short SUBJECT_DISTANCE_RANGE_UNKNOWN = 0;
   private static final String TAG = "ExifInterface";
   public static final String TAG_APERTURE_VALUE = "ApertureValue";
   public static final String TAG_ARTIST = "Artist";
   public static final String TAG_BITS_PER_SAMPLE = "BitsPerSample";
   public static final String TAG_BODY_SERIAL_NUMBER = "BodySerialNumber";
   public static final String TAG_BRIGHTNESS_VALUE = "BrightnessValue";
   @Deprecated
   public static final String TAG_CAMARA_OWNER_NAME = "CameraOwnerName";
   public static final String TAG_CAMERA_OWNER_NAME = "CameraOwnerName";
   public static final String TAG_CFA_PATTERN = "CFAPattern";
   public static final String TAG_COLOR_SPACE = "ColorSpace";
   public static final String TAG_COMPONENTS_CONFIGURATION = "ComponentsConfiguration";
   public static final String TAG_COMPRESSED_BITS_PER_PIXEL = "CompressedBitsPerPixel";
   public static final String TAG_COMPRESSION = "Compression";
   public static final String TAG_CONTRAST = "Contrast";
   public static final String TAG_COPYRIGHT = "Copyright";
   public static final String TAG_CUSTOM_RENDERED = "CustomRendered";
   public static final String TAG_DATETIME = "DateTime";
   public static final String TAG_DATETIME_DIGITIZED = "DateTimeDigitized";
   public static final String TAG_DATETIME_ORIGINAL = "DateTimeOriginal";
   public static final String TAG_DEFAULT_CROP_SIZE = "DefaultCropSize";
   public static final String TAG_DEVICE_SETTING_DESCRIPTION = "DeviceSettingDescription";
   public static final String TAG_DIGITAL_ZOOM_RATIO = "DigitalZoomRatio";
   public static final String TAG_DNG_VERSION = "DNGVersion";
   private static final String TAG_EXIF_IFD_POINTER = "ExifIFDPointer";
   public static final String TAG_EXIF_VERSION = "ExifVersion";
   public static final String TAG_EXPOSURE_BIAS_VALUE = "ExposureBiasValue";
   public static final String TAG_EXPOSURE_INDEX = "ExposureIndex";
   public static final String TAG_EXPOSURE_MODE = "ExposureMode";
   public static final String TAG_EXPOSURE_PROGRAM = "ExposureProgram";
   public static final String TAG_EXPOSURE_TIME = "ExposureTime";
   public static final String TAG_FILE_SOURCE = "FileSource";
   public static final String TAG_FLASH = "Flash";
   public static final String TAG_FLASHPIX_VERSION = "FlashpixVersion";
   public static final String TAG_FLASH_ENERGY = "FlashEnergy";
   public static final String TAG_FOCAL_LENGTH = "FocalLength";
   public static final String TAG_FOCAL_LENGTH_IN_35MM_FILM = "FocalLengthIn35mmFilm";
   public static final String TAG_FOCAL_PLANE_RESOLUTION_UNIT = "FocalPlaneResolutionUnit";
   public static final String TAG_FOCAL_PLANE_X_RESOLUTION = "FocalPlaneXResolution";
   public static final String TAG_FOCAL_PLANE_Y_RESOLUTION = "FocalPlaneYResolution";
   public static final String TAG_F_NUMBER = "FNumber";
   public static final String TAG_GAIN_CONTROL = "GainControl";
   public static final String TAG_GAMMA = "Gamma";
   public static final String TAG_GPS_ALTITUDE = "GPSAltitude";
   public static final String TAG_GPS_ALTITUDE_REF = "GPSAltitudeRef";
   public static final String TAG_GPS_AREA_INFORMATION = "GPSAreaInformation";
   public static final String TAG_GPS_DATESTAMP = "GPSDateStamp";
   public static final String TAG_GPS_DEST_BEARING = "GPSDestBearing";
   public static final String TAG_GPS_DEST_BEARING_REF = "GPSDestBearingRef";
   public static final String TAG_GPS_DEST_DISTANCE = "GPSDestDistance";
   public static final String TAG_GPS_DEST_DISTANCE_REF = "GPSDestDistanceRef";
   public static final String TAG_GPS_DEST_LATITUDE = "GPSDestLatitude";
   public static final String TAG_GPS_DEST_LATITUDE_REF = "GPSDestLatitudeRef";
   public static final String TAG_GPS_DEST_LONGITUDE = "GPSDestLongitude";
   public static final String TAG_GPS_DEST_LONGITUDE_REF = "GPSDestLongitudeRef";
   public static final String TAG_GPS_DIFFERENTIAL = "GPSDifferential";
   public static final String TAG_GPS_DOP = "GPSDOP";
   public static final String TAG_GPS_H_POSITIONING_ERROR = "GPSHPositioningError";
   public static final String TAG_GPS_IMG_DIRECTION = "GPSImgDirection";
   public static final String TAG_GPS_IMG_DIRECTION_REF = "GPSImgDirectionRef";
   private static final String TAG_GPS_INFO_IFD_POINTER = "GPSInfoIFDPointer";
   public static final String TAG_GPS_LATITUDE = "GPSLatitude";
   public static final String TAG_GPS_LATITUDE_REF = "GPSLatitudeRef";
   public static final String TAG_GPS_LONGITUDE = "GPSLongitude";
   public static final String TAG_GPS_LONGITUDE_REF = "GPSLongitudeRef";
   public static final String TAG_GPS_MAP_DATUM = "GPSMapDatum";
   public static final String TAG_GPS_MEASURE_MODE = "GPSMeasureMode";
   public static final String TAG_GPS_PROCESSING_METHOD = "GPSProcessingMethod";
   public static final String TAG_GPS_SATELLITES = "GPSSatellites";
   public static final String TAG_GPS_SPEED = "GPSSpeed";
   public static final String TAG_GPS_SPEED_REF = "GPSSpeedRef";
   public static final String TAG_GPS_STATUS = "GPSStatus";
   public static final String TAG_GPS_TIMESTAMP = "GPSTimeStamp";
   public static final String TAG_GPS_TRACK = "GPSTrack";
   public static final String TAG_GPS_TRACK_REF = "GPSTrackRef";
   public static final String TAG_GPS_VERSION_ID = "GPSVersionID";
   public static final String TAG_IMAGE_DESCRIPTION = "ImageDescription";
   public static final String TAG_IMAGE_LENGTH = "ImageLength";
   public static final String TAG_IMAGE_UNIQUE_ID = "ImageUniqueID";
   public static final String TAG_IMAGE_WIDTH = "ImageWidth";
   private static final String TAG_INTEROPERABILITY_IFD_POINTER = "InteroperabilityIFDPointer";
   public static final String TAG_INTEROPERABILITY_INDEX = "InteroperabilityIndex";
   public static final String TAG_ISO_SPEED = "ISOSpeed";
   public static final String TAG_ISO_SPEED_LATITUDE_YYY = "ISOSpeedLatitudeyyy";
   public static final String TAG_ISO_SPEED_LATITUDE_ZZZ = "ISOSpeedLatitudezzz";
   @Deprecated
   public static final String TAG_ISO_SPEED_RATINGS = "ISOSpeedRatings";
   public static final String TAG_JPEG_INTERCHANGE_FORMAT = "JPEGInterchangeFormat";
   public static final String TAG_JPEG_INTERCHANGE_FORMAT_LENGTH = "JPEGInterchangeFormatLength";
   public static final String TAG_LENS_MAKE = "LensMake";
   public static final String TAG_LENS_MODEL = "LensModel";
   public static final String TAG_LENS_SERIAL_NUMBER = "LensSerialNumber";
   public static final String TAG_LENS_SPECIFICATION = "LensSpecification";
   public static final String TAG_LIGHT_SOURCE = "LightSource";
   public static final String TAG_MAKE = "Make";
   public static final String TAG_MAKER_NOTE = "MakerNote";
   public static final String TAG_MAX_APERTURE_VALUE = "MaxApertureValue";
   public static final String TAG_METERING_MODE = "MeteringMode";
   public static final String TAG_MODEL = "Model";
   public static final String TAG_NEW_SUBFILE_TYPE = "NewSubfileType";
   public static final String TAG_OECF = "OECF";
   public static final String TAG_OFFSET_TIME = "OffsetTime";
   public static final String TAG_OFFSET_TIME_DIGITIZED = "OffsetTimeDigitized";
   public static final String TAG_OFFSET_TIME_ORIGINAL = "OffsetTimeOriginal";
   public static final String TAG_ORF_ASPECT_FRAME = "AspectFrame";
   private static final String TAG_ORF_CAMERA_SETTINGS_IFD_POINTER = "CameraSettingsIFDPointer";
   private static final String TAG_ORF_IMAGE_PROCESSING_IFD_POINTER = "ImageProcessingIFDPointer";
   public static final String TAG_ORF_PREVIEW_IMAGE_LENGTH = "PreviewImageLength";
   public static final String TAG_ORF_PREVIEW_IMAGE_START = "PreviewImageStart";
   public static final String TAG_ORF_THUMBNAIL_IMAGE = "ThumbnailImage";
   public static final String TAG_ORIENTATION = "Orientation";
   public static final String TAG_PHOTOGRAPHIC_SENSITIVITY = "PhotographicSensitivity";
   public static final String TAG_PHOTOMETRIC_INTERPRETATION = "PhotometricInterpretation";
   public static final String TAG_PIXEL_X_DIMENSION = "PixelXDimension";
   public static final String TAG_PIXEL_Y_DIMENSION = "PixelYDimension";
   public static final String TAG_PLANAR_CONFIGURATION = "PlanarConfiguration";
   public static final String TAG_PRIMARY_CHROMATICITIES = "PrimaryChromaticities";
   private static final ExifTag TAG_RAF_IMAGE_SIZE;
   public static final String TAG_RECOMMENDED_EXPOSURE_INDEX = "RecommendedExposureIndex";
   public static final String TAG_REFERENCE_BLACK_WHITE = "ReferenceBlackWhite";
   public static final String TAG_RELATED_SOUND_FILE = "RelatedSoundFile";
   public static final String TAG_RESOLUTION_UNIT = "ResolutionUnit";
   public static final String TAG_ROWS_PER_STRIP = "RowsPerStrip";
   public static final String TAG_RW2_ISO = "ISO";
   public static final String TAG_RW2_JPG_FROM_RAW = "JpgFromRaw";
   public static final String TAG_RW2_SENSOR_BOTTOM_BORDER = "SensorBottomBorder";
   public static final String TAG_RW2_SENSOR_LEFT_BORDER = "SensorLeftBorder";
   public static final String TAG_RW2_SENSOR_RIGHT_BORDER = "SensorRightBorder";
   public static final String TAG_RW2_SENSOR_TOP_BORDER = "SensorTopBorder";
   public static final String TAG_SAMPLES_PER_PIXEL = "SamplesPerPixel";
   public static final String TAG_SATURATION = "Saturation";
   public static final String TAG_SCENE_CAPTURE_TYPE = "SceneCaptureType";
   public static final String TAG_SCENE_TYPE = "SceneType";
   public static final String TAG_SENSING_METHOD = "SensingMethod";
   public static final String TAG_SENSITIVITY_TYPE = "SensitivityType";
   public static final String TAG_SHARPNESS = "Sharpness";
   public static final String TAG_SHUTTER_SPEED_VALUE = "ShutterSpeedValue";
   public static final String TAG_SOFTWARE = "Software";
   public static final String TAG_SPATIAL_FREQUENCY_RESPONSE = "SpatialFrequencyResponse";
   public static final String TAG_SPECTRAL_SENSITIVITY = "SpectralSensitivity";
   public static final String TAG_STANDARD_OUTPUT_SENSITIVITY = "StandardOutputSensitivity";
   public static final String TAG_STRIP_BYTE_COUNTS = "StripByteCounts";
   public static final String TAG_STRIP_OFFSETS = "StripOffsets";
   public static final String TAG_SUBFILE_TYPE = "SubfileType";
   public static final String TAG_SUBJECT_AREA = "SubjectArea";
   public static final String TAG_SUBJECT_DISTANCE = "SubjectDistance";
   public static final String TAG_SUBJECT_DISTANCE_RANGE = "SubjectDistanceRange";
   public static final String TAG_SUBJECT_LOCATION = "SubjectLocation";
   public static final String TAG_SUBSEC_TIME = "SubSecTime";
   public static final String TAG_SUBSEC_TIME_DIGITIZED = "SubSecTimeDigitized";
   public static final String TAG_SUBSEC_TIME_ORIGINAL = "SubSecTimeOriginal";
   private static final String TAG_SUB_IFD_POINTER = "SubIFDPointer";
   public static final String TAG_THUMBNAIL_IMAGE_LENGTH = "ThumbnailImageLength";
   public static final String TAG_THUMBNAIL_IMAGE_WIDTH = "ThumbnailImageWidth";
   public static final String TAG_THUMBNAIL_ORIENTATION = "ThumbnailOrientation";
   public static final String TAG_TRANSFER_FUNCTION = "TransferFunction";
   public static final String TAG_USER_COMMENT = "UserComment";
   public static final String TAG_WHITE_BALANCE = "WhiteBalance";
   public static final String TAG_WHITE_POINT = "WhitePoint";
   public static final String TAG_XMP = "Xmp";
   public static final String TAG_X_RESOLUTION = "XResolution";
   public static final String TAG_Y_CB_CR_COEFFICIENTS = "YCbCrCoefficients";
   public static final String TAG_Y_CB_CR_POSITIONING = "YCbCrPositioning";
   public static final String TAG_Y_CB_CR_SUB_SAMPLING = "YCbCrSubSampling";
   public static final String TAG_Y_RESOLUTION = "YResolution";
   private static final int WEBP_CHUNK_SIZE_BYTE_LENGTH = 4;
   private static final byte[] WEBP_CHUNK_TYPE_ANIM;
   private static final byte[] WEBP_CHUNK_TYPE_ANMF;
   private static final int WEBP_CHUNK_TYPE_BYTE_LENGTH = 4;
   private static final byte[] WEBP_CHUNK_TYPE_EXIF;
   private static final byte[] WEBP_CHUNK_TYPE_VP8;
   private static final byte[] WEBP_CHUNK_TYPE_VP8L;
   private static final byte[] WEBP_CHUNK_TYPE_VP8X;
   private static final int WEBP_CHUNK_TYPE_VP8X_DEFAULT_LENGTH = 10;
   private static final int WEBP_FILE_SIZE_BYTE_LENGTH = 4;
   private static final byte[] WEBP_SIGNATURE_1;
   private static final byte[] WEBP_SIGNATURE_2;
   private static final byte WEBP_VP8L_SIGNATURE = 47;
   private static final byte[] WEBP_VP8_SIGNATURE;
   @Deprecated
   public static final int WHITEBALANCE_AUTO = 0;
   @Deprecated
   public static final int WHITEBALANCE_MANUAL = 1;
   public static final short WHITE_BALANCE_AUTO = 0;
   public static final short WHITE_BALANCE_MANUAL = 1;
   public static final short Y_CB_CR_POSITIONING_CENTERED = 1;
   public static final short Y_CB_CR_POSITIONING_CO_SITED = 2;
   private static final HashMap<Integer, Integer> sExifPointerTagMap;
   private static final HashMap<Integer, ExifTag>[] sExifTagMapsForReading;
   private static final HashMap<String, ExifTag>[] sExifTagMapsForWriting;
   private static SimpleDateFormat sFormatterPrimary;
   private static SimpleDateFormat sFormatterSecondary;
   private static final HashSet<String> sTagSetForCompatibility;
   private boolean mAreThumbnailStripsConsecutive;
   private AssetManager.AssetInputStream mAssetInputStream;
   private final HashMap<String, ExifAttribute>[] mAttributes;
   private Set<Integer> mAttributesOffsets;
   private ByteOrder mExifByteOrder;
   private String mFilename;
   private boolean mHasThumbnail;
   private boolean mHasThumbnailStrips;
   private boolean mIsExifDataOnly;
   private int mMimeType;
   private boolean mModified;
   private int mOffsetToExifData;
   private int mOrfMakerNoteOffset;
   private int mOrfThumbnailLength;
   private int mOrfThumbnailOffset;
   private FileDescriptor mSeekableFileDescriptor;
   private byte[] mThumbnailBytes;
   private int mThumbnailCompression;
   private int mThumbnailLength;
   private int mThumbnailOffset;
   private boolean mXmpIsFromSeparateMarker;

   static {
      Integer var3 = 3;
      DEBUG = Log.isLoggable("ExifInterface", 3);
      Integer var7 = 1;
      Integer var8 = 2;
      Integer var5 = 8;
      ROTATION_ORDER = Arrays.asList(var7, 6, var3, var5);
      Integer var4 = 7;
      Integer var6 = 5;
      FLIPPED_ROTATION_ORDER = Arrays.asList(var8, var4, 4, var6);
      BITS_PER_SAMPLE_RGB = new int[]{8, 8, 8};
      BITS_PER_SAMPLE_GREYSCALE_1 = new int[]{4};
      BITS_PER_SAMPLE_GREYSCALE_2 = new int[]{8};
      JPEG_SIGNATURE = new byte[]{-1, -40, -1};
      HEIF_TYPE_FTYP = new byte[]{102, 116, 121, 112};
      HEIF_BRAND_MIF1 = new byte[]{109, 105, 102, 49};
      HEIF_BRAND_HEIC = new byte[]{104, 101, 105, 99};
      ORF_MAKER_NOTE_HEADER_1 = new byte[]{79, 76, 89, 77, 80, 0};
      ORF_MAKER_NOTE_HEADER_2 = new byte[]{79, 76, 89, 77, 80, 85, 83, 0, 73, 73};
      PNG_SIGNATURE = new byte[]{-119, 80, 78, 71, 13, 10, 26, 10};
      PNG_CHUNK_TYPE_EXIF = new byte[]{101, 88, 73, 102};
      PNG_CHUNK_TYPE_IHDR = new byte[]{73, 72, 68, 82};
      PNG_CHUNK_TYPE_IEND = new byte[]{73, 69, 78, 68};
      WEBP_SIGNATURE_1 = new byte[]{82, 73, 70, 70};
      WEBP_SIGNATURE_2 = new byte[]{87, 69, 66, 80};
      WEBP_CHUNK_TYPE_EXIF = new byte[]{69, 88, 73, 70};
      WEBP_VP8_SIGNATURE = new byte[]{-99, 1, 42};
      WEBP_CHUNK_TYPE_VP8X = "VP8X".getBytes(Charset.defaultCharset());
      WEBP_CHUNK_TYPE_VP8L = "VP8L".getBytes(Charset.defaultCharset());
      WEBP_CHUNK_TYPE_VP8 = "VP8 ".getBytes(Charset.defaultCharset());
      WEBP_CHUNK_TYPE_ANIM = "ANIM".getBytes(Charset.defaultCharset());
      WEBP_CHUNK_TYPE_ANMF = "ANMF".getBytes(Charset.defaultCharset());
      IFD_FORMAT_NAMES = new String[]{"", "BYTE", "STRING", "USHORT", "ULONG", "URATIONAL", "SBYTE", "UNDEFINED", "SSHORT", "SLONG", "SRATIONAL", "SINGLE", "DOUBLE", "IFD"};
      IFD_FORMAT_BYTES_PER_FORMAT = new int[]{0, 1, 1, 2, 4, 8, 1, 1, 2, 4, 8, 4, 8, 1};
      EXIF_ASCII_PREFIX = new byte[]{65, 83, 67, 73, 73, 0, 0, 0};
      ExifTag[] var13 = new ExifTag[]{new ExifTag("NewSubfileType", 254, 4), new ExifTag("SubfileType", 255, 4), new ExifTag("ImageWidth", 256, 3, 4), new ExifTag("ImageLength", 257, 3, 4), new ExifTag("BitsPerSample", 258, 3), new ExifTag("Compression", 259, 3), new ExifTag("PhotometricInterpretation", 262, 3), new ExifTag("ImageDescription", 270, 2), new ExifTag("Make", 271, 2), new ExifTag("Model", 272, 2), new ExifTag("StripOffsets", 273, 3, 4), new ExifTag("Orientation", 274, 3), new ExifTag("SamplesPerPixel", 277, 3), new ExifTag("RowsPerStrip", 278, 3, 4), new ExifTag("StripByteCounts", 279, 3, 4), new ExifTag("XResolution", 282, 5), new ExifTag("YResolution", 283, 5), new ExifTag("PlanarConfiguration", 284, 3), new ExifTag("ResolutionUnit", 296, 3), new ExifTag("TransferFunction", 301, 3), new ExifTag("Software", 305, 2), new ExifTag("DateTime", 306, 2), new ExifTag("Artist", 315, 2), new ExifTag("WhitePoint", 318, 5), new ExifTag("PrimaryChromaticities", 319, 5), new ExifTag("SubIFDPointer", 330, 4), new ExifTag("JPEGInterchangeFormat", 513, 4), new ExifTag("JPEGInterchangeFormatLength", 514, 4), new ExifTag("YCbCrCoefficients", 529, 5), new ExifTag("YCbCrSubSampling", 530, 3), new ExifTag("YCbCrPositioning", 531, 3), new ExifTag("ReferenceBlackWhite", 532, 5), new ExifTag("Copyright", 33432, 2), new ExifTag("ExifIFDPointer", 34665, 4), new ExifTag("GPSInfoIFDPointer", 34853, 4), new ExifTag("SensorTopBorder", 4, 4), new ExifTag("SensorLeftBorder", 5, 4), new ExifTag("SensorBottomBorder", 6, 4), new ExifTag("SensorRightBorder", 7, 4), new ExifTag("ISO", 23, 3), new ExifTag("JpgFromRaw", 46, 7), new ExifTag("Xmp", 700, 1)};
      IFD_TIFF_TAGS = var13;
      ExifTag[] var16 = new ExifTag[]{new ExifTag("ExposureTime", 33434, 5), new ExifTag("FNumber", 33437, 5), new ExifTag("ExposureProgram", 34850, 3), new ExifTag("SpectralSensitivity", 34852, 2), new ExifTag("PhotographicSensitivity", 34855, 3), new ExifTag("OECF", 34856, 7), new ExifTag("SensitivityType", 34864, 3), new ExifTag("StandardOutputSensitivity", 34865, 4), new ExifTag("RecommendedExposureIndex", 34866, 4), new ExifTag("ISOSpeed", 34867, 4), new ExifTag("ISOSpeedLatitudeyyy", 34868, 4), new ExifTag("ISOSpeedLatitudezzz", 34869, 4), new ExifTag("ExifVersion", 36864, 2), new ExifTag("DateTimeOriginal", 36867, 2), new ExifTag("DateTimeDigitized", 36868, 2), new ExifTag("OffsetTime", 36880, 2), new ExifTag("OffsetTimeOriginal", 36881, 2), new ExifTag("OffsetTimeDigitized", 36882, 2), new ExifTag("ComponentsConfiguration", 37121, 7), new ExifTag("CompressedBitsPerPixel", 37122, 5), new ExifTag("ShutterSpeedValue", 37377, 10), new ExifTag("ApertureValue", 37378, 5), new ExifTag("BrightnessValue", 37379, 10), new ExifTag("ExposureBiasValue", 37380, 10), new ExifTag("MaxApertureValue", 37381, 5), new ExifTag("SubjectDistance", 37382, 5), new ExifTag("MeteringMode", 37383, 3), new ExifTag("LightSource", 37384, 3), new ExifTag("Flash", 37385, 3), new ExifTag("FocalLength", 37386, 5), new ExifTag("SubjectArea", 37396, 3), new ExifTag("MakerNote", 37500, 7), new ExifTag("UserComment", 37510, 7), new ExifTag("SubSecTime", 37520, 2), new ExifTag("SubSecTimeOriginal", 37521, 2), new ExifTag("SubSecTimeDigitized", 37522, 2), new ExifTag("FlashpixVersion", 40960, 7), new ExifTag("ColorSpace", 40961, 3), new ExifTag("PixelXDimension", 40962, 3, 4), new ExifTag("PixelYDimension", 40963, 3, 4), new ExifTag("RelatedSoundFile", 40964, 2), new ExifTag("InteroperabilityIFDPointer", 40965, 4), new ExifTag("FlashEnergy", 41483, 5), new ExifTag("SpatialFrequencyResponse", 41484, 7), new ExifTag("FocalPlaneXResolution", 41486, 5), new ExifTag("FocalPlaneYResolution", 41487, 5), new ExifTag("FocalPlaneResolutionUnit", 41488, 3), new ExifTag("SubjectLocation", 41492, 3), new ExifTag("ExposureIndex", 41493, 5), new ExifTag("SensingMethod", 41495, 3), new ExifTag("FileSource", 41728, 7), new ExifTag("SceneType", 41729, 7), new ExifTag("CFAPattern", 41730, 7), new ExifTag("CustomRendered", 41985, 3), new ExifTag("ExposureMode", 41986, 3), new ExifTag("WhiteBalance", 41987, 3), new ExifTag("DigitalZoomRatio", 41988, 5), new ExifTag("FocalLengthIn35mmFilm", 41989, 3), new ExifTag("SceneCaptureType", 41990, 3), new ExifTag("GainControl", 41991, 3), new ExifTag("Contrast", 41992, 3), new ExifTag("Saturation", 41993, 3), new ExifTag("Sharpness", 41994, 3), new ExifTag("DeviceSettingDescription", 41995, 7), new ExifTag("SubjectDistanceRange", 41996, 3), new ExifTag("ImageUniqueID", 42016, 2), new ExifTag("CameraOwnerName", 42032, 2), new ExifTag("BodySerialNumber", 42033, 2), new ExifTag("LensSpecification", 42034, 5), new ExifTag("LensMake", 42035, 2), new ExifTag("LensModel", 42036, 2), new ExifTag("Gamma", 42240, 5), new ExifTag("DNGVersion", 50706, 1), new ExifTag("DefaultCropSize", 50720, 3, 4)};
      IFD_EXIF_TAGS = var16;
      ExifTag[] var11 = new ExifTag[]{new ExifTag("GPSVersionID", 0, 1), new ExifTag("GPSLatitudeRef", 1, 2), new ExifTag("GPSLatitude", 2, 5, 10), new ExifTag("GPSLongitudeRef", 3, 2), new ExifTag("GPSLongitude", 4, 5, 10), new ExifTag("GPSAltitudeRef", 5, 1), new ExifTag("GPSAltitude", 6, 5), new ExifTag("GPSTimeStamp", 7, 5), new ExifTag("GPSSatellites", 8, 2), new ExifTag("GPSStatus", 9, 2), new ExifTag("GPSMeasureMode", 10, 2), new ExifTag("GPSDOP", 11, 5), new ExifTag("GPSSpeedRef", 12, 2), new ExifTag("GPSSpeed", 13, 5), new ExifTag("GPSTrackRef", 14, 2), new ExifTag("GPSTrack", 15, 5), new ExifTag("GPSImgDirectionRef", 16, 2), new ExifTag("GPSImgDirection", 17, 5), new ExifTag("GPSMapDatum", 18, 2), new ExifTag("GPSDestLatitudeRef", 19, 2), new ExifTag("GPSDestLatitude", 20, 5), new ExifTag("GPSDestLongitudeRef", 21, 2), new ExifTag("GPSDestLongitude", 22, 5), new ExifTag("GPSDestBearingRef", 23, 2), new ExifTag("GPSDestBearing", 24, 5), new ExifTag("GPSDestDistanceRef", 25, 2), new ExifTag("GPSDestDistance", 26, 5), new ExifTag("GPSProcessingMethod", 27, 7), new ExifTag("GPSAreaInformation", 28, 7), new ExifTag("GPSDateStamp", 29, 2), new ExifTag("GPSDifferential", 30, 3), new ExifTag("GPSHPositioningError", 31, 5)};
      IFD_GPS_TAGS = var11;
      ExifTag[] var17 = new ExifTag[]{new ExifTag("InteroperabilityIndex", 1, 2)};
      IFD_INTEROPERABILITY_TAGS = var17;
      ExifTag[] var15 = new ExifTag[]{new ExifTag("NewSubfileType", 254, 4), new ExifTag("SubfileType", 255, 4), new ExifTag("ThumbnailImageWidth", 256, 3, 4), new ExifTag("ThumbnailImageLength", 257, 3, 4), new ExifTag("BitsPerSample", 258, 3), new ExifTag("Compression", 259, 3), new ExifTag("PhotometricInterpretation", 262, 3), new ExifTag("ImageDescription", 270, 2), new ExifTag("Make", 271, 2), new ExifTag("Model", 272, 2), new ExifTag("StripOffsets", 273, 3, 4), new ExifTag("ThumbnailOrientation", 274, 3), new ExifTag("SamplesPerPixel", 277, 3), new ExifTag("RowsPerStrip", 278, 3, 4), new ExifTag("StripByteCounts", 279, 3, 4), new ExifTag("XResolution", 282, 5), new ExifTag("YResolution", 283, 5), new ExifTag("PlanarConfiguration", 284, 3), new ExifTag("ResolutionUnit", 296, 3), new ExifTag("TransferFunction", 301, 3), new ExifTag("Software", 305, 2), new ExifTag("DateTime", 306, 2), new ExifTag("Artist", 315, 2), new ExifTag("WhitePoint", 318, 5), new ExifTag("PrimaryChromaticities", 319, 5), new ExifTag("SubIFDPointer", 330, 4), new ExifTag("JPEGInterchangeFormat", 513, 4), new ExifTag("JPEGInterchangeFormatLength", 514, 4), new ExifTag("YCbCrCoefficients", 529, 5), new ExifTag("YCbCrSubSampling", 530, 3), new ExifTag("YCbCrPositioning", 531, 3), new ExifTag("ReferenceBlackWhite", 532, 5), new ExifTag("Copyright", 33432, 2), new ExifTag("ExifIFDPointer", 34665, 4), new ExifTag("GPSInfoIFDPointer", 34853, 4), new ExifTag("DNGVersion", 50706, 1), new ExifTag("DefaultCropSize", 50720, 3, 4)};
      IFD_THUMBNAIL_TAGS = var15;
      TAG_RAF_IMAGE_SIZE = new ExifTag("StripOffsets", 273, 3);
      ExifTag[] var9 = new ExifTag[]{new ExifTag("ThumbnailImage", 256, 7), new ExifTag("CameraSettingsIFDPointer", 8224, 4), new ExifTag("ImageProcessingIFDPointer", 8256, 4)};
      ORF_MAKER_NOTE_TAGS = var9;
      ExifTag[] var18 = new ExifTag[]{new ExifTag("PreviewImageStart", 257, 4), new ExifTag("PreviewImageLength", 258, 4)};
      ORF_CAMERA_SETTINGS_TAGS = var18;
      ExifTag[] var14 = new ExifTag[]{new ExifTag("AspectFrame", 4371, 3)};
      ORF_IMAGE_PROCESSING_TAGS = var14;
      ExifTag[] var10 = new ExifTag[]{new ExifTag("ColorSpace", 55, 3)};
      PEF_TAGS = var10;
      ExifTag[][] var12 = new ExifTag[][]{var13, var16, var11, var17, var15, var13, var9, var18, var14, var10};
      EXIF_TAGS = var12;
      EXIF_POINTER_TAGS = new ExifTag[]{new ExifTag("SubIFDPointer", 330, 4), new ExifTag("ExifIFDPointer", 34665, 4), new ExifTag("GPSInfoIFDPointer", 34853, 4), new ExifTag("InteroperabilityIFDPointer", 40965, 4), new ExifTag("CameraSettingsIFDPointer", 8224, 1), new ExifTag("ImageProcessingIFDPointer", 8256, 1)};
      sExifTagMapsForReading = new HashMap[var12.length];
      sExifTagMapsForWriting = new HashMap[var12.length];
      sTagSetForCompatibility = new HashSet(Arrays.asList("FNumber", "DigitalZoomRatio", "ExposureTime", "SubjectDistance", "GPSTimeStamp"));
      sExifPointerTagMap = new HashMap();
      Charset var19 = Charset.forName("US-ASCII");
      ASCII = var19;
      IDENTIFIER_EXIF_APP1 = "Exif\u0000\u0000".getBytes(var19);
      IDENTIFIER_XMP_APP1 = "http://ns.adobe.com/xap/1.0/\u0000".getBytes(var19);
      SimpleDateFormat var20 = new SimpleDateFormat("yyyy:MM:dd HH:mm:ss", Locale.US);
      sFormatterPrimary = var20;
      var20.setTimeZone(TimeZone.getTimeZone("UTC"));
      var20 = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.US);
      sFormatterSecondary = var20;
      var20.setTimeZone(TimeZone.getTimeZone("UTC"));
      int var0 = 0;

      while(true) {
         ExifTag[][] var21 = EXIF_TAGS;
         if (var0 >= var21.length) {
            HashMap var22 = sExifPointerTagMap;
            var9 = EXIF_POINTER_TAGS;
            var22.put(var9[0].number, var6);
            var22.put(var9[1].number, var7);
            var22.put(var9[2].number, var8);
            var22.put(var9[3].number, var3);
            var22.put(var9[4].number, var4);
            var22.put(var9[5].number, var5);
            NON_ZERO_TIME_PATTERN = Pattern.compile(".*[1-9].*");
            GPS_TIMESTAMP_PATTERN = Pattern.compile("^(\\d{2}):(\\d{2}):(\\d{2})$");
            DATETIME_PRIMARY_FORMAT_PATTERN = Pattern.compile("^(\\d{4}):(\\d{2}):(\\d{2})\\s(\\d{2}):(\\d{2}):(\\d{2})$");
            DATETIME_SECONDARY_FORMAT_PATTERN = Pattern.compile("^(\\d{4})-(\\d{2})-(\\d{2})\\s(\\d{2}):(\\d{2}):(\\d{2})$");
            return;
         }

         sExifTagMapsForReading[var0] = new HashMap();
         sExifTagMapsForWriting[var0] = new HashMap();
         var10 = var21[var0];
         int var2 = var10.length;

         for(int var1 = 0; var1 < var2; ++var1) {
            ExifTag var23 = var10[var1];
            sExifTagMapsForReading[var0].put(var23.number, var23);
            sExifTagMapsForWriting[var0].put(var23.name, var23);
         }

         ++var0;
      }
   }

   public ExifInterface(File var1) throws IOException {
      ExifTag[][] var2 = EXIF_TAGS;
      this.mAttributes = new HashMap[var2.length];
      this.mAttributesOffsets = new HashSet(var2.length);
      this.mExifByteOrder = ByteOrder.BIG_ENDIAN;
      Objects.requireNonNull(var1, "file cannot be null");
      this.initForFilename(var1.getAbsolutePath());
   }

   public ExifInterface(FileDescriptor param1) throws IOException {
      // $FF: Couldn't be decompiled
   }

   public ExifInterface(InputStream var1) throws IOException {
      this(var1, 0);
   }

   public ExifInterface(InputStream var1, int var2) throws IOException {
      ExifTag[][] var3 = EXIF_TAGS;
      this.mAttributes = new HashMap[var3.length];
      this.mAttributesOffsets = new HashSet(var3.length);
      this.mExifByteOrder = ByteOrder.BIG_ENDIAN;
      Objects.requireNonNull(var1, "inputStream cannot be null");
      this.mFilename = null;
      boolean var4;
      if (var2 == 1) {
         var4 = true;
      } else {
         var4 = false;
      }

      if (var4) {
         var1 = new BufferedInputStream((InputStream)var1, IDENTIFIER_EXIF_APP1.length);
         BufferedInputStream var5 = (BufferedInputStream)var1;
         if (!isExifDataOnly((BufferedInputStream)var1)) {
            Log.w("ExifInterface", "Given data does not follow the structure of an Exif-only data.");
            return;
         }

         this.mIsExifDataOnly = true;
         this.mAssetInputStream = null;
         this.mSeekableFileDescriptor = null;
      } else if (var1 instanceof AssetManager.AssetInputStream) {
         this.mAssetInputStream = (AssetManager.AssetInputStream)var1;
         this.mSeekableFileDescriptor = null;
      } else {
         label24: {
            if (var1 instanceof FileInputStream) {
               FileInputStream var6 = (FileInputStream)var1;
               if (isSeekableFD(var6.getFD())) {
                  this.mAssetInputStream = null;
                  this.mSeekableFileDescriptor = var6.getFD();
                  break label24;
               }
            }

            this.mAssetInputStream = null;
            this.mSeekableFileDescriptor = null;
         }
      }

      this.loadAttributes((InputStream)var1);
   }

   public ExifInterface(String var1) throws IOException {
      ExifTag[][] var2 = EXIF_TAGS;
      this.mAttributes = new HashMap[var2.length];
      this.mAttributesOffsets = new HashSet(var2.length);
      this.mExifByteOrder = ByteOrder.BIG_ENDIAN;
      Objects.requireNonNull(var1, "filename cannot be null");
      this.initForFilename(var1);
   }

   private void addDefaultValuesForCompatibility() {
      String var1 = this.getAttribute("DateTimeOriginal");
      if (var1 != null && this.getAttribute("DateTime") == null) {
         this.mAttributes[0].put("DateTime", ExifInterface.ExifAttribute.createString(var1));
      }

      if (this.getAttribute("ImageWidth") == null) {
         this.mAttributes[0].put("ImageWidth", ExifInterface.ExifAttribute.createULong(0L, this.mExifByteOrder));
      }

      if (this.getAttribute("ImageLength") == null) {
         this.mAttributes[0].put("ImageLength", ExifInterface.ExifAttribute.createULong(0L, this.mExifByteOrder));
      }

      if (this.getAttribute("Orientation") == null) {
         this.mAttributes[0].put("Orientation", ExifInterface.ExifAttribute.createULong(0L, this.mExifByteOrder));
      }

      if (this.getAttribute("LightSource") == null) {
         this.mAttributes[1].put("LightSource", ExifInterface.ExifAttribute.createULong(0L, this.mExifByteOrder));
      }

   }

   private String convertDecimalDegree(double var1) {
      long var5 = (long)var1;
      var1 -= (double)var5;
      long var7 = (long)(var1 * 60.0);
      long var3 = Math.round((var1 - (double)var7 / 60.0) * 3600.0 * 1.0E7);
      StringBuilder var9 = new StringBuilder();
      var9.append(var5);
      var9.append("/1,");
      var9.append(var7);
      var9.append("/1,");
      var9.append(var3);
      var9.append("/10000000");
      return var9.toString();
   }

   private static double convertRationalLatLonToDouble(String param0, String param1) {
      // $FF: Couldn't be decompiled
   }

   private void copyChunksUpToGivenChunkType(ByteOrderedDataInputStream var1, ByteOrderedDataOutputStream var2, byte[] var3, byte[] var4) throws IOException {
      byte[] var5;
      do {
         var5 = new byte[4];
         if (var1.read(var5) != 4) {
            StringBuilder var8 = new StringBuilder();
            var8.append("Encountered invalid length while copying WebP chunks up tochunk type ");
            Charset var6 = ASCII;
            var8.append(new String(var3, var6));
            String var7;
            if (var4 == null) {
               var7 = "";
            } else {
               StringBuilder var9 = new StringBuilder();
               var9.append(" or ");
               var9.append(new String(var4, var6));
               var7 = var9.toString();
            }

            var8.append(var7);
            throw new IOException(var8.toString());
         }

         this.copyWebPChunk(var1, var2, var5);
      } while(!Arrays.equals(var5, var3) && (var4 == null || !Arrays.equals(var5, var4)));

   }

   private void copyWebPChunk(ByteOrderedDataInputStream var1, ByteOrderedDataOutputStream var2, byte[] var3) throws IOException {
      int var5 = var1.readInt();
      var2.write(var3);
      var2.writeInt(var5);
      int var4 = var5;
      if (var5 % 2 == 1) {
         var4 = var5 + 1;
      }

      ExifInterfaceUtils.copy(var1, var2, var4);
   }

   private ExifAttribute getExifAttribute(String var1) {
      Objects.requireNonNull(var1, "tag shouldn't be null");
      String var3 = var1;
      if ("ISOSpeedRatings".equals(var1)) {
         if (DEBUG) {
            Log.d("ExifInterface", "getExifAttribute: Replacing TAG_ISO_SPEED_RATINGS with TAG_PHOTOGRAPHIC_SENSITIVITY.");
         }

         var3 = "PhotographicSensitivity";
      }

      for(int var2 = 0; var2 < EXIF_TAGS.length; ++var2) {
         ExifAttribute var4 = (ExifAttribute)this.mAttributes[var2].get(var3);
         if (var4 != null) {
            return var4;
         }
      }

      return null;
   }

   private void getHeifAttributes(SeekableByteOrderedDataInputStream param1) throws IOException {
      // $FF: Couldn't be decompiled
   }

   private void getJpegAttributes(ByteOrderedDataInputStream var1, int var2, int var3) throws IOException {
      boolean var8 = DEBUG;
      String var9 = "ExifInterface";
      StringBuilder var10;
      if (var8) {
         var10 = new StringBuilder();
         var10.append("getJpegAttributes starting with: ");
         var10.append(var1);
         Log.d("ExifInterface", var10.toString());
      }

      var1.setByteOrder(ByteOrder.BIG_ENDIAN);
      int var4 = var1.readByte();
      StringBuilder var12;
      if (var4 != -1) {
         var12 = new StringBuilder();
         var12.append("Invalid marker: ");
         var12.append(Integer.toHexString(var4 & 255));
         throw new IOException(var12.toString());
      } else if (var1.readByte() != -40) {
         var12 = new StringBuilder();
         var12.append("Invalid marker: ");
         var12.append(Integer.toHexString(var4 & 255));
         throw new IOException(var12.toString());
      } else {
         var4 = 2;

         while(true) {
            int var5 = var1.readByte();
            if (var5 != -1) {
               var12 = new StringBuilder();
               var12.append("Invalid marker:");
               var12.append(Integer.toHexString(var5 & 255));
               throw new IOException(var12.toString());
            }

            byte var7 = var1.readByte();
            var8 = DEBUG;
            if (var8) {
               var10 = new StringBuilder();
               var10.append("Found JPEG segment indicator: ");
               var10.append(Integer.toHexString(var7 & 255));
               Log.d(var9, var10.toString());
            }

            if (var7 == -39 || var7 == -38) {
               var1.setByteOrder(this.mExifByteOrder);
               return;
            }

            int var6 = var1.readUnsignedShort() - 2;
            var5 = var4 + 1 + 1 + 2;
            if (var8) {
               var10 = new StringBuilder();
               var10.append("JPEG segment: ");
               var10.append(Integer.toHexString(var7 & 255));
               var10.append(" (length: ");
               var10.append(var6 + 2);
               var10.append(")");
               Log.d(var9, var10.toString());
            }

            if (var6 < 0) {
               throw new IOException("Invalid length");
            }

            label98: {
               byte[] var13;
               if (var7 != -31) {
                  if (var7 != -2) {
                     label92:
                     switch (var7) {
                        default:
                           switch (var7) {
                              case -59:
                              case -58:
                              case -57:
                                 break;
                              default:
                                 switch (var7) {
                                    case -55:
                                    case -54:
                                    case -53:
                                       break;
                                    default:
                                       switch (var7) {
                                          case -51:
                                          case -50:
                                          case -49:
                                             break;
                                          default:
                                             var4 = var6;
                                             break label92;
                                       }
                                 }
                           }
                        case -64:
                        case -63:
                        case -62:
                        case -61:
                           var1.skipFully(1);
                           HashMap var11 = this.mAttributes[var3];
                           String var14;
                           if (var3 != 4) {
                              var14 = "ImageLength";
                           } else {
                              var14 = "ThumbnailImageLength";
                           }

                           var11.put(var14, ExifInterface.ExifAttribute.createULong((long)var1.readUnsignedShort(), this.mExifByteOrder));
                           var11 = this.mAttributes[var3];
                           if (var3 != 4) {
                              var14 = "ImageWidth";
                           } else {
                              var14 = "ThumbnailImageWidth";
                           }

                           var11.put(var14, ExifInterface.ExifAttribute.createULong((long)var1.readUnsignedShort(), this.mExifByteOrder));
                           var4 = var6 - 5;
                     }

                     var6 = var4;
                     break label98;
                  }

                  var13 = new byte[var6];
                  if (var1.read(var13) != var6) {
                     throw new IOException("Invalid exif");
                  }

                  if (this.getAttribute("UserComment") == null) {
                     this.mAttributes[1].put("UserComment", ExifInterface.ExifAttribute.createString(new String(var13, ASCII)));
                  }

                  var4 = var5;
               } else {
                  byte[] var15 = new byte[var6];
                  var1.readFully(var15);
                  var13 = IDENTIFIER_EXIF_APP1;
                  if (ExifInterfaceUtils.startsWith(var15, var13)) {
                     var15 = Arrays.copyOfRange(var15, var13.length, var6);
                     this.mOffsetToExifData = var2 + var5 + var13.length;
                     this.readExifSegment(var15, var3);
                     this.setThumbnailData(new ByteOrderedDataInputStream(var15));
                  } else {
                     var13 = IDENTIFIER_XMP_APP1;
                     if (ExifInterfaceUtils.startsWith(var15, var13)) {
                        var4 = var13.length;
                        var13 = Arrays.copyOfRange(var15, var13.length, var6);
                        if (this.getAttribute("Xmp") == null) {
                           this.mAttributes[0].put("Xmp", new ExifAttribute(1, var13.length, (long)(var5 + var4), var13));
                           this.mXmpIsFromSeparateMarker = true;
                        }
                     }
                  }

                  var4 = var5 + var6;
               }

               var6 = 0;
               var5 = var4;
            }

            if (var6 < 0) {
               throw new IOException("Invalid length");
            }

            var1.skipFully(var6);
            var4 = var5 + var6;
         }
      }
   }

   private int getMimeType(BufferedInputStream var1) throws IOException {
      var1.mark(5000);
      byte[] var2 = new byte[5000];
      var1.read(var2);
      var1.reset();
      if (isJpegFormat(var2)) {
         return 4;
      } else if (this.isRafFormat(var2)) {
         return 9;
      } else if (this.isHeifFormat(var2)) {
         return 12;
      } else if (this.isOrfFormat(var2)) {
         return 7;
      } else if (this.isRw2Format(var2)) {
         return 10;
      } else if (this.isPngFormat(var2)) {
         return 13;
      } else {
         return this.isWebpFormat(var2) ? 14 : 0;
      }
   }

   private void getOrfAttributes(SeekableByteOrderedDataInputStream var1) throws IOException {
      this.getRawAttributes(var1);
      ExifAttribute var10 = (ExifAttribute)this.mAttributes[1].get("MakerNote");
      if (var10 != null) {
         SeekableByteOrderedDataInputStream var8 = new SeekableByteOrderedDataInputStream(var10.bytes);
         var8.setByteOrder(this.mExifByteOrder);
         byte[] var6 = ORF_MAKER_NOTE_HEADER_1;
         byte[] var9 = new byte[var6.length];
         var8.readFully(var9);
         var8.seek(0L);
         byte[] var11 = ORF_MAKER_NOTE_HEADER_2;
         byte[] var7 = new byte[var11.length];
         var8.readFully(var7);
         if (Arrays.equals(var9, var6)) {
            var8.seek(8L);
         } else if (Arrays.equals(var7, var11)) {
            var8.seek(12L);
         }

         this.readImageFileDirectory(var8, 6);
         ExifAttribute var13 = (ExifAttribute)this.mAttributes[7].get("PreviewImageStart");
         var10 = (ExifAttribute)this.mAttributes[7].get("PreviewImageLength");
         if (var13 != null && var10 != null) {
            this.mAttributes[5].put("JPEGInterchangeFormat", var13);
            this.mAttributes[5].put("JPEGInterchangeFormatLength", var10);
         }

         var10 = (ExifAttribute)this.mAttributes[8].get("AspectFrame");
         if (var10 != null) {
            int[] var12 = (int[])var10.getValue(this.mExifByteOrder);
            if (var12 != null && var12.length == 4) {
               if (var12[2] > var12[0] && var12[3] > var12[1]) {
                  int var5 = var12[2] - var12[0] + 1;
                  int var4 = var12[3] - var12[1] + 1;
                  int var3 = var5;
                  int var2 = var4;
                  if (var5 < var4) {
                     var3 = var5 + var4;
                     var2 = var3 - var4;
                     var3 -= var2;
                  }

                  var13 = ExifInterface.ExifAttribute.createUShort(var3, this.mExifByteOrder);
                  var10 = ExifInterface.ExifAttribute.createUShort(var2, this.mExifByteOrder);
                  this.mAttributes[0].put("ImageWidth", var13);
                  this.mAttributes[0].put("ImageLength", var10);
               }
            } else {
               StringBuilder var14 = new StringBuilder();
               var14.append("Invalid aspect frame values. frame=");
               var14.append(Arrays.toString(var12));
               Log.w("ExifInterface", var14.toString());
            }
         }
      }

   }

   private void getPngAttributes(ByteOrderedDataInputStream var1) throws IOException {
      StringBuilder var4;
      if (DEBUG) {
         var4 = new StringBuilder();
         var4.append("getPngAttributes starting with: ");
         var4.append(var1);
         Log.d("ExifInterface", var4.toString());
      }

      var1.setByteOrder(ByteOrder.BIG_ENDIAN);
      byte[] var19 = PNG_SIGNATURE;
      var1.skipFully(var19.length);
      int var2 = var19.length + 0;

      while(true) {
         IOException var16;
         boolean var10001;
         int var3;
         label98: {
            try {
               var3 = var1.readInt();
               var19 = new byte[4];
               if (var1.read(var19) == 4) {
                  break label98;
               }
            } catch (EOFException var15) {
               var10001 = false;
               break;
            }

            try {
               var16 = new IOException("Encountered invalid length while parsing PNG chunktype");
               throw var16;
            } catch (EOFException var14) {
               var10001 = false;
               break;
            }
         }

         var2 = var2 + 4 + 4;
         if (var2 == 16) {
            label112: {
               label87:
               try {
                  if (!Arrays.equals(var19, PNG_CHUNK_TYPE_IHDR)) {
                     break label87;
                  }
                  break label112;
               } catch (EOFException var13) {
                  var10001 = false;
                  break;
               }

               try {
                  var16 = new IOException("Encountered invalid PNG file--IHDR chunk should appearas the first chunk");
                  throw var16;
               } catch (EOFException var6) {
                  var10001 = false;
                  break;
               }
            }
         }

         label106: {
            try {
               if (Arrays.equals(var19, PNG_CHUNK_TYPE_IEND)) {
                  break label106;
               }
            } catch (EOFException var11) {
               var10001 = false;
               break;
            }

            CRC32 var17;
            IOException var20;
            label77: {
               label107: {
                  try {
                     if (Arrays.equals(var19, PNG_CHUNK_TYPE_EXIF)) {
                        byte[] var5 = new byte[var3];
                        if (var1.read(var5) != var3) {
                           break label107;
                        }

                        var3 = var1.readInt();
                        var17 = new CRC32();
                        var17.update(var19);
                        var17.update(var5);
                        if ((int)var17.getValue() != var3) {
                           break label77;
                        }

                        this.mOffsetToExifData = var2;
                        this.readExifSegment(var5, 0);
                        this.validateImages();
                        var1 = new ByteOrderedDataInputStream(var5);
                        this.setThumbnailData(var1);
                        break label106;
                     }
                  } catch (EOFException var12) {
                     var10001 = false;
                     break;
                  }

                  var3 += 4;

                  try {
                     var1.skipFully(var3);
                  } catch (EOFException var10) {
                     var10001 = false;
                     break;
                  }

                  var2 += var3;
                  continue;
               }

               try {
                  StringBuilder var18 = new StringBuilder();
                  var18.append("Failed to read given length for given PNG chunk type: ");
                  var18.append(ExifInterfaceUtils.byteArrayToHexString(var19));
                  var20 = new IOException(var18.toString());
                  throw var20;
               } catch (EOFException var9) {
                  var10001 = false;
                  break;
               }
            }

            try {
               var4 = new StringBuilder();
               var4.append("Encountered invalid CRC value for PNG-EXIF chunk.\n recorded CRC value: ");
               var4.append(var3);
               var4.append(", calculated CRC value: ");
               var4.append(var17.getValue());
               var20 = new IOException(var4.toString());
               throw var20;
            } catch (EOFException var8) {
               var10001 = false;
               break;
            }
         }

         try {
            return;
         } catch (EOFException var7) {
            var10001 = false;
            break;
         }
      }

      throw new IOException("Encountered corrupt PNG file.");
   }

   private void getRafAttributes(ByteOrderedDataInputStream var1) throws IOException {
      boolean var6 = DEBUG;
      StringBuilder var7;
      if (var6) {
         var7 = new StringBuilder();
         var7.append("getRafAttributes starting with: ");
         var7.append(var1);
         Log.d("ExifInterface", var7.toString());
      }

      var1.skipFully(84);
      byte[] var9 = new byte[4];
      byte[] var8 = new byte[4];
      byte[] var14 = new byte[4];
      var1.read(var9);
      var1.read(var8);
      var1.read(var14);
      int var4 = ByteBuffer.wrap(var9).getInt();
      int var3 = ByteBuffer.wrap(var8).getInt();
      int var2 = ByteBuffer.wrap(var14).getInt();
      var14 = new byte[var3];
      var1.skipFully(var4 - var1.position());
      var1.read(var14);
      this.getJpegAttributes(new ByteOrderedDataInputStream(var14), var4, 5);
      var1.skipFully(var2 - var1.position());
      var1.setByteOrder(ByteOrder.BIG_ENDIAN);
      var3 = var1.readInt();
      if (var6) {
         var7 = new StringBuilder();
         var7.append("numberOfDirectoryEntry: ");
         var7.append(var3);
         Log.d("ExifInterface", var7.toString());
      }

      for(var2 = 0; var2 < var3; ++var2) {
         var4 = var1.readUnsignedShort();
         int var5 = var1.readUnsignedShort();
         if (var4 == TAG_RAF_IMAGE_SIZE.number) {
            short var12 = var1.readShort();
            short var13 = var1.readShort();
            ExifAttribute var10 = ExifInterface.ExifAttribute.createUShort(var12, this.mExifByteOrder);
            ExifAttribute var15 = ExifInterface.ExifAttribute.createUShort(var13, this.mExifByteOrder);
            this.mAttributes[0].put("ImageLength", var10);
            this.mAttributes[0].put("ImageWidth", var15);
            if (DEBUG) {
               StringBuilder var11 = new StringBuilder();
               var11.append("Updated to length: ");
               var11.append(var12);
               var11.append(", width: ");
               var11.append(var13);
               Log.d("ExifInterface", var11.toString());
            }

            return;
         }

         var1.skipFully(var5);
      }

   }

   private void getRawAttributes(SeekableByteOrderedDataInputStream var1) throws IOException {
      this.parseTiffHeaders(var1);
      this.readImageFileDirectory(var1, 0);
      this.updateImageSizeValues(var1, 0);
      this.updateImageSizeValues(var1, 5);
      this.updateImageSizeValues(var1, 4);
      this.validateImages();
      if (this.mMimeType == 8) {
         ExifAttribute var2 = (ExifAttribute)this.mAttributes[1].get("MakerNote");
         if (var2 != null) {
            var1 = new SeekableByteOrderedDataInputStream(var2.bytes);
            var1.setByteOrder(this.mExifByteOrder);
            var1.skipFully(6);
            this.readImageFileDirectory(var1, 9);
            var2 = (ExifAttribute)this.mAttributes[9].get("ColorSpace");
            if (var2 != null) {
               this.mAttributes[1].put("ColorSpace", var2);
            }
         }
      }

   }

   private void getRw2Attributes(SeekableByteOrderedDataInputStream var1) throws IOException {
      if (DEBUG) {
         StringBuilder var2 = new StringBuilder();
         var2.append("getRw2Attributes starting with: ");
         var2.append(var1);
         Log.d("ExifInterface", var2.toString());
      }

      this.getRawAttributes(var1);
      ExifAttribute var3 = (ExifAttribute)this.mAttributes[0].get("JpgFromRaw");
      if (var3 != null) {
         this.getJpegAttributes(new ByteOrderedDataInputStream(var3.bytes), (int)var3.bytesOffset, 5);
      }

      ExifAttribute var4 = (ExifAttribute)this.mAttributes[0].get("ISO");
      var3 = (ExifAttribute)this.mAttributes[1].get("PhotographicSensitivity");
      if (var4 != null && var3 == null) {
         this.mAttributes[1].put("PhotographicSensitivity", var4);
      }

   }

   private void getStandaloneAttributes(SeekableByteOrderedDataInputStream var1) throws IOException {
      byte[] var2 = IDENTIFIER_EXIF_APP1;
      var1.skipFully(var2.length);
      byte[] var3 = new byte[var1.available()];
      var1.readFully(var3);
      this.mOffsetToExifData = var2.length;
      this.readExifSegment(var3, 0);
   }

   private void getWebpAttributes(ByteOrderedDataInputStream var1) throws IOException {
      if (DEBUG) {
         StringBuilder var6 = new StringBuilder();
         var6.append("getWebpAttributes starting with: ");
         var6.append(var1);
         Log.d("ExifInterface", var6.toString());
      }

      var1.setByteOrder(ByteOrder.LITTLE_ENDIAN);
      var1.skipFully(WEBP_SIGNATURE_1.length);
      int var4 = var1.readInt() + 8;
      byte[] var15 = WEBP_SIGNATURE_2;
      var1.skipFully(var15.length);
      int var2 = var15.length + 8;

      boolean var10001;
      IOException var14;
      while(true) {
         int var3;
         try {
            var15 = new byte[4];
            if (var1.read(var15) != 4) {
               break;
            }

            var3 = var1.readInt();
         } catch (EOFException var13) {
            var10001 = false;
            throw new IOException("Encountered corrupt WebP file.");
         }

         int var5 = var2 + 4 + 4;

         label101: {
            try {
               if (Arrays.equals(WEBP_CHUNK_TYPE_EXIF, var15)) {
                  byte[] var7 = new byte[var3];
                  if (var1.read(var7) != var3) {
                     break label101;
                  }

                  this.mOffsetToExifData = var5;
                  this.readExifSegment(var7, 0);
                  var1 = new ByteOrderedDataInputStream(var7);
                  this.setThumbnailData(var1);
                  return;
               }
            } catch (EOFException var12) {
               var10001 = false;
               throw new IOException("Encountered corrupt WebP file.");
            }

            var2 = var3;
            if (var3 % 2 == 1) {
               var2 = var3 + 1;
            }

            var3 = var5 + var2;
            if (var3 != var4) {
               if (var3 <= var4) {
                  try {
                     var1.skipFully(var2);
                  } catch (EOFException var9) {
                     var10001 = false;
                     throw new IOException("Encountered corrupt WebP file.");
                  }

                  var2 = var3;
                  continue;
               } else {
                  try {
                     var14 = new IOException("Encountered WebP file with invalid chunk size");
                     throw var14;
                  } catch (EOFException var10) {
                     var10001 = false;
                     throw new IOException("Encountered corrupt WebP file.");
                  }
               }
            }

            return;
         }

         try {
            StringBuilder var16 = new StringBuilder();
            var16.append("Failed to read given length for given PNG chunk type: ");
            var16.append(ExifInterfaceUtils.byteArrayToHexString(var15));
            var14 = new IOException(var16.toString());
            throw var14;
         } catch (EOFException var8) {
            var10001 = false;
            throw new IOException("Encountered corrupt WebP file.");
         }
      }

      try {
         var14 = new IOException("Encountered invalid length while parsing WebP chunktype");
         throw var14;
      } catch (EOFException var11) {
         var10001 = false;
         throw new IOException("Encountered corrupt WebP file.");
      }
   }

   private static Pair<Integer, Integer> guessDataFormat(String var0) {
      boolean var8 = var0.contains(",");
      int var1 = 1;
      Integer var10 = 2;
      Integer var11 = -1;
      Pair var21;
      Pair var23;
      if (var8) {
         String[] var12 = var0.split(",", -1);
         var23 = guessDataFormat(var12[0]);
         var21 = var23;
         if ((Integer)var23.first == 2) {
            return var23;
         } else {
            for(; var1 < var12.length; ++var1) {
               var23 = guessDataFormat(var12[var1]);
               int var2;
               if (!((Integer)var23.first).equals(var21.first) && !((Integer)var23.second).equals(var21.first)) {
                  var2 = -1;
               } else {
                  var2 = (Integer)var21.first;
               }

               int var3;
               if ((Integer)var21.second == -1 || !((Integer)var23.first).equals(var21.second) && !((Integer)var23.second).equals(var21.second)) {
                  var3 = -1;
               } else {
                  var3 = (Integer)var21.second;
               }

               if (var2 == -1 && var3 == -1) {
                  return new Pair(var10, var11);
               }

               if (var2 == -1) {
                  var21 = new Pair(var3, var11);
               } else if (var3 == -1) {
                  var21 = new Pair(var2, var11);
               }
            }

            return var21;
         }
      } else {
         boolean var10001;
         if (var0.contains("/")) {
            String[] var22 = var0.split("/", -1);
            if (var22.length == 2) {
               long var4;
               long var6;
               try {
                  var6 = (long)Double.parseDouble(var22[0]);
                  var4 = (long)Double.parseDouble(var22[1]);
               } catch (NumberFormatException var17) {
                  var10001 = false;
                  return new Pair(var10, var11);
               }

               if (var6 >= 0L && var4 >= 0L) {
                  if (var6 <= 2147483647L && var4 <= 2147483647L) {
                     try {
                        return new Pair(10, 5);
                     } catch (NumberFormatException var15) {
                        var10001 = false;
                     }
                  } else {
                     try {
                        return new Pair(5, var11);
                     } catch (NumberFormatException var14) {
                        var10001 = false;
                     }
                  }
               } else {
                  try {
                     var21 = new Pair(10, var11);
                     return var21;
                  } catch (NumberFormatException var16) {
                     var10001 = false;
                  }
               }
            }

            return new Pair(var10, var11);
         } else {
            label141: {
               Long var9;
               try {
                  var9 = Long.parseLong(var0);
                  if (var9 >= 0L && var9 <= 65535L) {
                     return new Pair(3, 4);
                  }
               } catch (NumberFormatException var19) {
                  var10001 = false;
                  break label141;
               }

               try {
                  if (var9 < 0L) {
                     return new Pair(9, var11);
                  }
               } catch (NumberFormatException var20) {
                  var10001 = false;
                  break label141;
               }

               try {
                  var23 = new Pair(4, var11);
                  return var23;
               } catch (NumberFormatException var18) {
                  var10001 = false;
               }
            }

            try {
               Double.parseDouble(var0);
               var21 = new Pair(12, var11);
               return var21;
            } catch (NumberFormatException var13) {
               return new Pair(var10, var11);
            }
         }
      }
   }

   private void handleThumbnailFromJfif(ByteOrderedDataInputStream var1, HashMap var2) throws IOException {
      ExifAttribute var6 = (ExifAttribute)var2.get("JPEGInterchangeFormat");
      ExifAttribute var8 = (ExifAttribute)var2.get("JPEGInterchangeFormatLength");
      if (var6 != null && var8 != null) {
         int var4 = var6.getIntValue(this.mExifByteOrder);
         int var5 = var8.getIntValue(this.mExifByteOrder);
         int var3 = var4;
         if (this.mMimeType == 7) {
            var3 = var4 + this.mOrfMakerNoteOffset;
         }

         if (var3 > 0 && var5 > 0) {
            this.mHasThumbnail = true;
            if (this.mFilename == null && this.mAssetInputStream == null && this.mSeekableFileDescriptor == null) {
               byte[] var9 = new byte[var5];
               var1.skip((long)var3);
               var1.read(var9);
               this.mThumbnailBytes = var9;
            }

            this.mThumbnailOffset = var3;
            this.mThumbnailLength = var5;
         }

         if (DEBUG) {
            StringBuilder var7 = new StringBuilder();
            var7.append("Setting thumbnail attributes with offset: ");
            var7.append(var3);
            var7.append(", length: ");
            var7.append(var5);
            Log.d("ExifInterface", var7.toString());
         }
      }

   }

   private void handleThumbnailFromStrips(ByteOrderedDataInputStream var1, HashMap var2) throws IOException {
      ExifAttribute var11 = (ExifAttribute)var2.get("StripOffsets");
      ExifAttribute var12 = (ExifAttribute)var2.get("StripByteCounts");
      if (var11 != null && var12 != null) {
         long[] var15 = ExifInterfaceUtils.convertToLongArray(var11.getValue(this.mExifByteOrder));
         long[] var13 = ExifInterfaceUtils.convertToLongArray(var12.getValue(this.mExifByteOrder));
         if (var15 != null && var15.length != 0) {
            if (var13 == null || var13.length == 0) {
               Log.w("ExifInterface", "stripByteCounts should not be null or have zero length.");
               return;
            }

            if (var15.length != var13.length) {
               Log.w("ExifInterface", "stripOffsets and stripByteCounts should have same length.");
               return;
            }

            long var9 = 0L;
            int var4 = var13.length;

            int var3;
            for(var3 = 0; var3 < var4; ++var3) {
               var9 += var13[var3];
            }

            int var6 = (int)var9;
            byte[] var17 = new byte[var6];
            this.mAreThumbnailStripsConsecutive = true;
            this.mHasThumbnailStrips = true;
            this.mHasThumbnail = true;
            var4 = 0;
            int var5 = 0;

            for(var3 = 0; var4 < var15.length; ++var4) {
               int var8 = (int)var15[var4];
               int var7 = (int)var13[var4];
               if (var4 < var15.length - 1 && (long)(var8 + var7) != var15[var4 + 1]) {
                  this.mAreThumbnailStripsConsecutive = false;
               }

               var8 -= var5;
               if (var8 < 0) {
                  Log.d("ExifInterface", "Invalid strip offset value");
                  return;
               }

               var9 = (long)var8;
               StringBuilder var14;
               if (var1.skip(var9) != var9) {
                  var14 = new StringBuilder();
                  var14.append("Failed to skip ");
                  var14.append(var8);
                  var14.append(" bytes.");
                  Log.d("ExifInterface", var14.toString());
                  return;
               }

               byte[] var16 = new byte[var7];
               if (var1.read(var16) != var7) {
                  var14 = new StringBuilder();
                  var14.append("Failed to read ");
                  var14.append(var7);
                  var14.append(" bytes.");
                  Log.d("ExifInterface", var14.toString());
                  return;
               }

               var5 = var5 + var8 + var7;
               System.arraycopy(var16, 0, var17, var3, var7);
               var3 += var7;
            }

            this.mThumbnailBytes = var17;
            if (this.mAreThumbnailStripsConsecutive) {
               this.mThumbnailOffset = (int)var15[0];
               this.mThumbnailLength = var6;
            }
         } else {
            Log.w("ExifInterface", "stripOffsets should not be null or have zero length.");
         }
      }

   }

   private void initForFilename(String param1) throws IOException {
      // $FF: Couldn't be decompiled
   }

   private static boolean isExifDataOnly(BufferedInputStream var0) throws IOException {
      byte[] var2 = IDENTIFIER_EXIF_APP1;
      var0.mark(var2.length);
      var2 = new byte[var2.length];
      var0.read(var2);
      var0.reset();
      int var1 = 0;

      while(true) {
         byte[] var3 = IDENTIFIER_EXIF_APP1;
         if (var1 >= var3.length) {
            return true;
         }

         if (var2[var1] != var3[var1]) {
            return false;
         }

         ++var1;
      }
   }

   private boolean isHeifFormat(byte[] param1) throws IOException {
      // $FF: Couldn't be decompiled
   }

   private static boolean isJpegFormat(byte[] var0) throws IOException {
      int var1 = 0;

      while(true) {
         byte[] var2 = JPEG_SIGNATURE;
         if (var1 >= var2.length) {
            return true;
         }

         if (var0[var1] != var2[var1]) {
            return false;
         }

         ++var1;
      }
   }

   private boolean isOrfFormat(byte[] param1) throws IOException {
      // $FF: Couldn't be decompiled
   }

   private boolean isPngFormat(byte[] var1) throws IOException {
      int var2 = 0;

      while(true) {
         byte[] var3 = PNG_SIGNATURE;
         if (var2 >= var3.length) {
            return true;
         }

         if (var1[var2] != var3[var2]) {
            return false;
         }

         ++var2;
      }
   }

   private boolean isRafFormat(byte[] var1) throws IOException {
      byte[] var3 = "FUJIFILMCCD-RAW".getBytes(Charset.defaultCharset());

      for(int var2 = 0; var2 < var3.length; ++var2) {
         if (var1[var2] != var3[var2]) {
            return false;
         }
      }

      return true;
   }

   private boolean isRw2Format(byte[] param1) throws IOException {
      // $FF: Couldn't be decompiled
   }

   private static boolean isSeekableFD(FileDescriptor var0) {
      if (VERSION.SDK_INT >= 21) {
         try {
            ExifInterfaceUtils.Api21Impl.lseek(var0, 0L, OsConstants.SEEK_CUR);
            return true;
         } catch (Exception var1) {
            if (DEBUG) {
               Log.d("ExifInterface", "The file descriptor for the given input is not seekable");
            }
         }
      }

      return false;
   }

   private boolean isSupportedDataType(HashMap var1) throws IOException {
      ExifAttribute var3 = (ExifAttribute)var1.get("BitsPerSample");
      if (var3 != null) {
         int[] var6 = (int[])var3.getValue(this.mExifByteOrder);
         int[] var4 = BITS_PER_SAMPLE_RGB;
         if (Arrays.equals(var4, var6)) {
            return true;
         }

         if (this.mMimeType == 3) {
            ExifAttribute var5 = (ExifAttribute)var1.get("PhotometricInterpretation");
            if (var5 != null) {
               int var2 = var5.getIntValue(this.mExifByteOrder);
               if (var2 == 1 && Arrays.equals(var6, BITS_PER_SAMPLE_GREYSCALE_2) || var2 == 6 && Arrays.equals(var6, var4)) {
                  return true;
               }
            }
         }
      }

      if (DEBUG) {
         Log.d("ExifInterface", "Unsupported data type value");
      }

      return false;
   }

   private static boolean isSupportedFormatForSavingAttributes(int var0) {
      return var0 == 4 || var0 == 13 || var0 == 14;
   }

   public static boolean isSupportedMimeType(String var0) {
      Objects.requireNonNull(var0, "mimeType shouldn't be null");
      var0 = var0.toLowerCase(Locale.ROOT);
      var0.hashCode();
      switch (var0) {
         case "image/x-fuji-raf":
         case "image/x-samsung-srw":
         case "image/x-sony-arw":
         case "image/heic":
         case "image/heif":
         case "image/jpeg":
         case "image/webp":
         case "image/x-adobe-dng":
         case "image/x-panasonic-rw2":
         case "image/png":
         case "image/x-pentax-pef":
         case "image/x-olympus-orf":
         case "image/x-nikon-nef":
         case "image/x-nikon-nrw":
         case "image/x-canon-cr2":
            return true;
         default:
            return false;
      }
   }

   private boolean isThumbnail(HashMap var1) throws IOException {
      ExifAttribute var4 = (ExifAttribute)var1.get("ImageLength");
      ExifAttribute var5 = (ExifAttribute)var1.get("ImageWidth");
      if (var4 != null && var5 != null) {
         int var3 = var4.getIntValue(this.mExifByteOrder);
         int var2 = var5.getIntValue(this.mExifByteOrder);
         if (var3 <= 512 && var2 <= 512) {
            return true;
         }
      }

      return false;
   }

   private boolean isWebpFormat(byte[] var1) throws IOException {
      int var2 = 0;

      while(true) {
         byte[] var3 = WEBP_SIGNATURE_1;
         if (var2 >= var3.length) {
            var2 = 0;

            while(true) {
               var3 = WEBP_SIGNATURE_2;
               if (var2 >= var3.length) {
                  return true;
               }

               if (var1[WEBP_SIGNATURE_1.length + var2 + 4] != var3[var2]) {
                  return false;
               }

               ++var2;
            }
         }

         if (var1[var2] != var3[var2]) {
            return false;
         }

         ++var2;
      }
   }

   private void loadAttributes(InputStream param1) {
      // $FF: Couldn't be decompiled
   }

   private static Long parseDateTime(String var0, String var1, String var2) {
      if (var0 != null && NON_ZERO_TIME_PATTERN.matcher(var0).matches()) {
         ParsePosition var13 = new ParsePosition(0);

         Date var12;
         boolean var10001;
         try {
            var12 = sFormatterPrimary.parse(var0, var13);
         } catch (IllegalArgumentException var18) {
            var10001 = false;
            return null;
         }

         Date var11 = var12;
         if (var12 == null) {
            Date var22;
            try {
               var22 = sFormatterSecondary.parse(var0, var13);
            } catch (IllegalArgumentException var17) {
               var10001 = false;
               return null;
            }

            var11 = var22;
            if (var22 == null) {
               return null;
            }
         }

         long var8;
         try {
            var8 = var11.getTime();
         } catch (IllegalArgumentException var16) {
            var10001 = false;
            return null;
         }

         long var6 = var8;
         if (var2 != null) {
            label92: {
               byte var3 = 1;

               int var4;
               int var5;
               boolean var10;
               try {
                  var0 = var2.substring(0, 1);
                  var4 = Integer.parseInt(var2.substring(1, 3));
                  var5 = Integer.parseInt(var2.substring(4, 6));
                  var10 = "+".equals(var0);
               } catch (IllegalArgumentException var15) {
                  var10001 = false;
                  return null;
               }

               if (!var10) {
                  var6 = var8;

                  try {
                     if (!"-".equals(var0)) {
                        break label92;
                     }
                  } catch (IllegalArgumentException var21) {
                     var10001 = false;
                     return null;
                  }
               }

               var6 = var8;

               try {
                  if (!":".equals(var2.substring(3, 4))) {
                     break label92;
                  }
               } catch (IllegalArgumentException var20) {
                  var10001 = false;
                  return null;
               }

               var6 = var8;
               if (var4 <= 14) {
                  label64: {
                     try {
                        if ("-".equals(var0)) {
                           break label64;
                        }
                     } catch (IllegalArgumentException var19) {
                        var10001 = false;
                        return null;
                     }

                     var3 = -1;
                  }

                  var6 = var8 + (long)((var4 * 60 + var5) * 60 * 1000 * var3);
               }
            }
         }

         var8 = var6;
         if (var1 != null) {
            try {
               var8 = var6 + ExifInterfaceUtils.parseSubSeconds(var1);
            } catch (IllegalArgumentException var14) {
               var10001 = false;
               return null;
            }
         }

         return var8;
      } else {
         return null;
      }
   }

   private void parseTiffHeaders(ByteOrderedDataInputStream var1) throws IOException {
      ByteOrder var4 = this.readByteOrder(var1);
      this.mExifByteOrder = var4;
      var1.setByteOrder(var4);
      int var3 = var1.readUnsignedShort();
      int var2 = this.mMimeType;
      StringBuilder var5;
      if (var2 != 7 && var2 != 10 && var3 != 42) {
         var5 = new StringBuilder();
         var5.append("Invalid start code: ");
         var5.append(Integer.toHexString(var3));
         throw new IOException(var5.toString());
      } else {
         var2 = var1.readInt();
         if (var2 >= 8) {
            var2 -= 8;
            if (var2 > 0) {
               var1.skipFully(var2);
            }

         } else {
            var5 = new StringBuilder();
            var5.append("Invalid first Ifd offset: ");
            var5.append(var2);
            throw new IOException(var5.toString());
         }
      }
   }

   private void printAttributes() {
      for(int var1 = 0; var1 < this.mAttributes.length; ++var1) {
         StringBuilder var2 = new StringBuilder();
         var2.append("The size of tag group[");
         var2.append(var1);
         var2.append("]: ");
         var2.append(this.mAttributes[var1].size());
         Log.d("ExifInterface", var2.toString());
         Iterator var6 = this.mAttributes[var1].entrySet().iterator();

         while(var6.hasNext()) {
            Map.Entry var4 = (Map.Entry)var6.next();
            ExifAttribute var5 = (ExifAttribute)var4.getValue();
            StringBuilder var3 = new StringBuilder();
            var3.append("tagName: ");
            var3.append((String)var4.getKey());
            var3.append(", tagType: ");
            var3.append(var5.toString());
            var3.append(", tagValue: '");
            var3.append(var5.getStringValue(this.mExifByteOrder));
            var3.append("'");
            Log.d("ExifInterface", var3.toString());
         }
      }

   }

   private ByteOrder readByteOrder(ByteOrderedDataInputStream var1) throws IOException {
      short var2 = var1.readShort();
      if (var2 != 18761) {
         if (var2 == 19789) {
            if (DEBUG) {
               Log.d("ExifInterface", "readExifSegment: Byte Align MM");
            }

            return ByteOrder.BIG_ENDIAN;
         } else {
            StringBuilder var3 = new StringBuilder();
            var3.append("Invalid byte order: ");
            var3.append(Integer.toHexString(var2));
            throw new IOException(var3.toString());
         }
      } else {
         if (DEBUG) {
            Log.d("ExifInterface", "readExifSegment: Byte Align II");
         }

         return ByteOrder.LITTLE_ENDIAN;
      }
   }

   private void readExifSegment(byte[] var1, int var2) throws IOException {
      SeekableByteOrderedDataInputStream var3 = new SeekableByteOrderedDataInputStream(var1);
      this.parseTiffHeaders(var3);
      this.readImageFileDirectory(var3, var2);
   }

   private void readImageFileDirectory(SeekableByteOrderedDataInputStream var1, int var2) throws IOException {
      this.mAttributesOffsets.add(var1.mPosition);
      short var5 = var1.readShort();
      boolean var10 = DEBUG;
      String var17 = "ExifInterface";
      StringBuilder var18;
      if (var10) {
         var18 = new StringBuilder();
         var18.append("numberOfDirectoryEntry: ");
         var18.append(var5);
         Log.d("ExifInterface", var18.toString());
      }

      if (var5 > 0) {
         long var11;
         for(short var6 = 0; var6 < var5; ++var6) {
            int var9 = var1.readUnsignedShort();
            int var4 = var1.readUnsignedShort();
            int var8 = var1.readInt();
            long var15 = (long)var1.position() + 4L;
            ExifTag var19 = (ExifTag)sExifTagMapsForReading[var2].get(var9);
            var10 = DEBUG;
            if (var10) {
               String var25;
               if (var19 != null) {
                  var25 = var19.name;
               } else {
                  var25 = null;
               }

               Log.d(var17, String.format("ifdType: %d, tagNumber: %d, tagName: %s, dataFormat: %d, numberOfComponents: %d", var2, var9, var25, var4, var8));
            }

            int var3;
            boolean var23;
            label151: {
               label150: {
                  if (var19 == null) {
                     if (var10) {
                        var18 = new StringBuilder();
                        var18.append("Skip the tag entry since tag number is not defined: ");
                        var18.append(var9);
                        Log.d(var17, var18.toString());
                     }
                  } else {
                     label148: {
                        if (var4 > 0) {
                           int[] var27 = IFD_FORMAT_BYTES_PER_FORMAT;
                           if (var4 < var27.length) {
                              if (var19.isFormatCompatible(var4)) {
                                 var3 = var4;
                                 if (var4 == 7) {
                                    var3 = var19.primaryFormat;
                                 }

                                 long var13 = (long)var8 * (long)var27[var3];
                                 if (var13 >= 0L && var13 <= 2147483647L) {
                                    var23 = true;
                                    var11 = var13;
                                    break label151;
                                 }

                                 var11 = var13;
                                 var4 = var3;
                                 if (var10) {
                                    var18 = new StringBuilder();
                                    var18.append("Skip the tag entry since the number of components is invalid: ");
                                    var18.append(var8);
                                    Log.d(var17, var18.toString());
                                    var11 = var13;
                                    var4 = var3;
                                 }
                                 break label150;
                              }

                              if (var10) {
                                 var18 = new StringBuilder();
                                 var18.append("Skip the tag entry since data format (");
                                 var18.append(IFD_FORMAT_NAMES[var4]);
                                 var18.append(") is unexpected for tag: ");
                                 var18.append(var19.name);
                                 Log.d(var17, var18.toString());
                              }
                              break label148;
                           }
                        }

                        if (var10) {
                           var18 = new StringBuilder();
                           var18.append("Skip the tag entry since data format is invalid: ");
                           var18.append(var4);
                           Log.d(var17, var18.toString());
                        }
                     }
                  }

                  var11 = 0L;
               }

               boolean var7 = false;
               var3 = var4;
               var23 = var7;
            }

            if (!var23) {
               var1.seek(var15);
            } else {
               ExifAttribute var29;
               if (var11 > 4L) {
                  var4 = var1.readInt();
                  if (var10) {
                     var18 = new StringBuilder();
                     var18.append("seek to data offset: ");
                     var18.append(var4);
                     Log.d(var17, var18.toString());
                  }

                  if (this.mMimeType == 7) {
                     if ("MakerNote".equals(var19.name)) {
                        this.mOrfMakerNoteOffset = var4;
                     } else if (var2 == 6 && "ThumbnailImage".equals(var19.name)) {
                        this.mOrfThumbnailOffset = var4;
                        this.mOrfThumbnailLength = var8;
                        ExifAttribute var20 = ExifInterface.ExifAttribute.createUShort(6, this.mExifByteOrder);
                        ExifAttribute var21 = ExifInterface.ExifAttribute.createULong((long)this.mOrfThumbnailOffset, this.mExifByteOrder);
                        var29 = ExifInterface.ExifAttribute.createULong((long)this.mOrfThumbnailLength, this.mExifByteOrder);
                        this.mAttributes[4].put("Compression", var20);
                        this.mAttributes[4].put("JPEGInterchangeFormat", var21);
                        this.mAttributes[4].put("JPEGInterchangeFormatLength", var29);
                     }
                  }

                  var1.seek((long)var4);
               }

               Integer var28 = (Integer)sExifPointerTagMap.get(var9);
               if (var10) {
                  var18 = new StringBuilder();
                  var18.append("nextIfdType: ");
                  var18.append(var28);
                  var18.append(" byteCount: ");
                  var18.append(var11);
                  Log.d(var17, var18.toString());
               }

               if (var28 != null) {
                  label164: {
                     var11 = -1L;
                     if (var3 != 3) {
                        if (var3 == 4) {
                           var11 = var1.readUnsignedInt();
                           break label164;
                        }

                        if (var3 != 8) {
                           if (var3 != 9 && var3 != 13) {
                              break label164;
                           }

                           var3 = var1.readInt();
                        } else {
                           var3 = var1.readShort();
                        }
                     } else {
                        var3 = var1.readUnsignedShort();
                     }

                     var11 = (long)var3;
                  }

                  if (var10) {
                     Log.d(var17, String.format("Offset: %d, tagName: %s", var11, var19.name));
                  }

                  StringBuilder var26;
                  if (var11 > 0L) {
                     if (!this.mAttributesOffsets.contains((int)var11)) {
                        var1.seek(var11);
                        this.readImageFileDirectory(var1, var28);
                     } else if (var10) {
                        var26 = new StringBuilder();
                        var26.append("Skip jump into the IFD since it has already been read: IfdType ");
                        var26.append(var28);
                        var26.append(" (at ");
                        var26.append(var11);
                        var26.append(")");
                        Log.d(var17, var26.toString());
                     }
                  } else if (var10) {
                     var26 = new StringBuilder();
                     var26.append("Skip jump into the IFD since its offset is invalid: ");
                     var26.append(var11);
                     Log.d(var17, var26.toString());
                  }

                  var1.seek(var15);
               } else {
                  var4 = var1.position();
                  int var24 = this.mOffsetToExifData;
                  byte[] var30 = new byte[(int)var11];
                  var1.readFully(var30);
                  var29 = new ExifAttribute(var3, var8, (long)(var4 + var24), var30);
                  this.mAttributes[var2].put(var19.name, var29);
                  if ("DNGVersion".equals(var19.name)) {
                     this.mMimeType = 3;
                  }

                  if (("Make".equals(var19.name) || "Model".equals(var19.name)) && var29.getStringValue(this.mExifByteOrder).contains("PENTAX") || "Compression".equals(var19.name) && var29.getIntValue(this.mExifByteOrder) == 65535) {
                     this.mMimeType = 8;
                  }

                  if ((long)var1.position() != var15) {
                     var1.seek(var15);
                  }
               }
            }
         }

         var2 = var1.readInt();
         var10 = DEBUG;
         if (var10) {
            Log.d(var17, String.format("nextIfdOffset: %d", var2));
         }

         var11 = (long)var2;
         StringBuilder var22;
         if (var11 > 0L) {
            if (!this.mAttributesOffsets.contains(var2)) {
               var1.seek(var11);
               if (this.mAttributes[4].isEmpty()) {
                  this.readImageFileDirectory(var1, 4);
               } else if (this.mAttributes[5].isEmpty()) {
                  this.readImageFileDirectory(var1, 5);
               }
            } else if (var10) {
               var22 = new StringBuilder();
               var22.append("Stop reading file since re-reading an IFD may cause an infinite loop: ");
               var22.append(var2);
               Log.d(var17, var22.toString());
            }
         } else if (var10) {
            var22 = new StringBuilder();
            var22.append("Stop reading file since a wrong offset may cause an infinite loop: ");
            var22.append(var2);
            Log.d(var17, var22.toString());
         }

      }
   }

   private void removeAttribute(String var1) {
      for(int var2 = 0; var2 < EXIF_TAGS.length; ++var2) {
         this.mAttributes[var2].remove(var1);
      }

   }

   private void replaceInvalidTags(int var1, String var2, String var3) {
      if (!this.mAttributes[var1].isEmpty() && this.mAttributes[var1].get(var2) != null) {
         HashMap[] var4 = this.mAttributes;
         var4[var1].put(var3, var4[var1].get(var2));
         this.mAttributes[var1].remove(var2);
      }

   }

   private void retrieveJpegImageSize(SeekableByteOrderedDataInputStream var1, int var2) throws IOException {
      ExifAttribute var5 = (ExifAttribute)this.mAttributes[var2].get("ImageLength");
      ExifAttribute var6 = (ExifAttribute)this.mAttributes[var2].get("ImageWidth");
      if (var5 == null || var6 == null) {
         var5 = (ExifAttribute)this.mAttributes[var2].get("JPEGInterchangeFormat");
         var6 = (ExifAttribute)this.mAttributes[var2].get("JPEGInterchangeFormatLength");
         if (var5 != null && var6 != null) {
            int var4 = var5.getIntValue(this.mExifByteOrder);
            int var3 = var5.getIntValue(this.mExifByteOrder);
            var1.seek((long)var4);
            byte[] var7 = new byte[var3];
            var1.read(var7);
            this.getJpegAttributes(new ByteOrderedDataInputStream(var7), var4, var2);
         }
      }

   }

   private void saveJpegAttributes(InputStream var1, OutputStream var2) throws IOException {
      if (DEBUG) {
         StringBuilder var5 = new StringBuilder();
         var5.append("saveJpegAttributes starting with (inputStream: ");
         var5.append(var1);
         var5.append(", outputStream: ");
         var5.append(var2);
         var5.append(")");
         Log.d("ExifInterface", var5.toString());
      }

      ByteOrderedDataInputStream var10 = new ByteOrderedDataInputStream(var1);
      ByteOrderedDataOutputStream var6 = new ByteOrderedDataOutputStream(var2, ByteOrder.BIG_ENDIAN);
      if (var10.readByte() != -1) {
         throw new IOException("Invalid marker");
      } else {
         var6.writeByte(-1);
         if (var10.readByte() != -40) {
            throw new IOException("Invalid marker");
         } else {
            var6.writeByte(-40);
            var2 = null;
            ExifAttribute var7 = var2;
            if (this.getAttribute("Xmp") != null) {
               var7 = var2;
               if (this.mXmpIsFromSeparateMarker) {
                  var7 = (ExifAttribute)this.mAttributes[0].remove("Xmp");
               }
            }

            var6.writeByte(-1);
            var6.writeByte(-31);
            this.writeExifSegment(var6);
            if (var7 != null) {
               this.mAttributes[0].put("Xmp", var7);
            }

            byte[] var8 = new byte[4096];

            while(var10.readByte() == -1) {
               int var3 = var10.readByte();
               if (var3 == -39 || var3 == -38) {
                  var6.writeByte(-1);
                  var6.writeByte(var3);
                  ExifInterfaceUtils.copy(var10, var6);
                  return;
               }

               int var4;
               if (var3 != -31) {
                  var6.writeByte(-1);
                  var6.writeByte(var3);
                  var3 = var10.readUnsignedShort();
                  var6.writeUnsignedShort(var3);
                  var3 -= 2;
                  if (var3 < 0) {
                     throw new IOException("Invalid length");
                  }

                  while(var3 > 0) {
                     var4 = var10.read(var8, 0, Math.min(var3, 4096));
                     if (var4 < 0) {
                        break;
                     }

                     var6.write(var8, 0, var4);
                     var3 -= var4;
                  }
               } else {
                  var4 = var10.readUnsignedShort() - 2;
                  if (var4 < 0) {
                     throw new IOException("Invalid length");
                  }

                  byte[] var9 = new byte[6];
                  if (var4 >= 6) {
                     if (var10.read(var9) != 6) {
                        throw new IOException("Invalid exif");
                     }

                     if (Arrays.equals(var9, IDENTIFIER_EXIF_APP1)) {
                        var10.skipFully(var4 - 6);
                        continue;
                     }
                  }

                  var6.writeByte(-1);
                  var6.writeByte(var3);
                  var6.writeUnsignedShort(var4 + 2);
                  var3 = var4;
                  if (var4 >= 6) {
                     var3 = var4 - 6;
                     var6.write(var9);
                  }

                  while(var3 > 0) {
                     var4 = var10.read(var8, 0, Math.min(var3, 4096));
                     if (var4 < 0) {
                        break;
                     }

                     var6.write(var8, 0, var4);
                     var3 -= var4;
                  }
               }
            }

            throw new IOException("Invalid marker");
         }
      }
   }

   private void savePngAttributes(InputStream param1, OutputStream param2) throws IOException {
      // $FF: Couldn't be decompiled
   }

   private void saveWebpAttributes(InputStream param1, OutputStream param2) throws IOException {
      // $FF: Couldn't be decompiled
   }

   private void setThumbnailData(ByteOrderedDataInputStream var1) throws IOException {
      HashMap var4 = this.mAttributes[4];
      ExifAttribute var3 = (ExifAttribute)var4.get("Compression");
      if (var3 != null) {
         int var2 = var3.getIntValue(this.mExifByteOrder);
         this.mThumbnailCompression = var2;
         if (var2 != 1) {
            if (var2 == 6) {
               this.handleThumbnailFromJfif(var1, var4);
               return;
            }

            if (var2 != 7) {
               return;
            }
         }

         if (this.isSupportedDataType(var4)) {
            this.handleThumbnailFromStrips(var1, var4);
         }
      } else {
         this.mThumbnailCompression = 6;
         this.handleThumbnailFromJfif(var1, var4);
      }

   }

   private static boolean shouldSupportSeek(int var0) {
      return var0 != 4 && var0 != 9 && var0 != 13 && var0 != 14;
   }

   private void swapBasedOnImageSize(int var1, int var2) throws IOException {
      if (!this.mAttributes[var1].isEmpty() && !this.mAttributes[var2].isEmpty()) {
         ExifAttribute var7 = (ExifAttribute)this.mAttributes[var1].get("ImageLength");
         ExifAttribute var9 = (ExifAttribute)this.mAttributes[var1].get("ImageWidth");
         ExifAttribute var10 = (ExifAttribute)this.mAttributes[var2].get("ImageLength");
         ExifAttribute var8 = (ExifAttribute)this.mAttributes[var2].get("ImageWidth");
         if (var7 != null && var9 != null) {
            if (var10 != null && var8 != null) {
               int var6 = var7.getIntValue(this.mExifByteOrder);
               int var5 = var9.getIntValue(this.mExifByteOrder);
               int var3 = var10.getIntValue(this.mExifByteOrder);
               int var4 = var8.getIntValue(this.mExifByteOrder);
               if (var6 < var3 && var5 < var4) {
                  HashMap[] var12 = this.mAttributes;
                  HashMap var11 = var12[var1];
                  var12[var1] = var12[var2];
                  var12[var2] = var11;
               }
            } else if (DEBUG) {
               Log.d("ExifInterface", "Second image does not contain valid size information");
            }
         } else if (DEBUG) {
            Log.d("ExifInterface", "First image does not contain valid size information");
         }

      } else {
         if (DEBUG) {
            Log.d("ExifInterface", "Cannot perform swap since only one image data exists");
         }

      }
   }

   private void updateImageSizeValues(SeekableByteOrderedDataInputStream var1, int var2) throws IOException {
      ExifAttribute var9 = (ExifAttribute)this.mAttributes[var2].get("DefaultCropSize");
      ExifAttribute var11 = (ExifAttribute)this.mAttributes[var2].get("SensorTopBorder");
      ExifAttribute var7 = (ExifAttribute)this.mAttributes[var2].get("SensorLeftBorder");
      ExifAttribute var10 = (ExifAttribute)this.mAttributes[var2].get("SensorBottomBorder");
      ExifAttribute var8 = (ExifAttribute)this.mAttributes[var2].get("SensorRightBorder");
      ExifAttribute var12;
      if (var9 == null) {
         if (var11 != null && var7 != null && var10 != null && var8 != null) {
            int var4 = var11.getIntValue(this.mExifByteOrder);
            int var3 = var10.getIntValue(this.mExifByteOrder);
            int var6 = var8.getIntValue(this.mExifByteOrder);
            int var5 = var7.getIntValue(this.mExifByteOrder);
            if (var3 > var4 && var6 > var5) {
               var7 = ExifInterface.ExifAttribute.createUShort(var3 - var4, this.mExifByteOrder);
               var12 = ExifInterface.ExifAttribute.createUShort(var6 - var5, this.mExifByteOrder);
               this.mAttributes[var2].put("ImageLength", var7);
               this.mAttributes[var2].put("ImageWidth", var12);
            }
         } else {
            this.retrieveJpegImageSize(var1, var2);
         }
      } else {
         StringBuilder var13;
         if (var9.format == 5) {
            Rational[] var15 = (Rational[])var9.getValue(this.mExifByteOrder);
            if (var15 == null || var15.length != 2) {
               var13 = new StringBuilder();
               var13.append("Invalid crop size values. cropSize=");
               var13.append(Arrays.toString(var15));
               Log.w("ExifInterface", var13.toString());
               return;
            }

            var12 = ExifInterface.ExifAttribute.createURational(var15[0], this.mExifByteOrder);
            var7 = ExifInterface.ExifAttribute.createURational(var15[1], this.mExifByteOrder);
         } else {
            int[] var14 = (int[])var9.getValue(this.mExifByteOrder);
            if (var14 == null || var14.length != 2) {
               var13 = new StringBuilder();
               var13.append("Invalid crop size values. cropSize=");
               var13.append(Arrays.toString(var14));
               Log.w("ExifInterface", var13.toString());
               return;
            }

            var12 = ExifInterface.ExifAttribute.createUShort(var14[0], this.mExifByteOrder);
            var7 = ExifInterface.ExifAttribute.createUShort(var14[1], this.mExifByteOrder);
         }

         this.mAttributes[var2].put("ImageWidth", var12);
         this.mAttributes[var2].put("ImageLength", var7);
      }

   }

   private void validateImages() throws IOException {
      this.swapBasedOnImageSize(0, 5);
      this.swapBasedOnImageSize(0, 4);
      this.swapBasedOnImageSize(5, 4);
      ExifAttribute var1 = (ExifAttribute)this.mAttributes[1].get("PixelXDimension");
      ExifAttribute var2 = (ExifAttribute)this.mAttributes[1].get("PixelYDimension");
      if (var1 != null && var2 != null) {
         this.mAttributes[0].put("ImageWidth", var1);
         this.mAttributes[0].put("ImageLength", var2);
      }

      if (this.mAttributes[4].isEmpty() && this.isThumbnail(this.mAttributes[5])) {
         HashMap[] var3 = this.mAttributes;
         var3[4] = var3[5];
         var3[5] = new HashMap();
      }

      if (!this.isThumbnail(this.mAttributes[4])) {
         Log.d("ExifInterface", "No image meets the size requirements of a thumbnail image.");
      }

      this.replaceInvalidTags(0, "ThumbnailOrientation", "Orientation");
      this.replaceInvalidTags(0, "ThumbnailImageLength", "ImageLength");
      this.replaceInvalidTags(0, "ThumbnailImageWidth", "ImageWidth");
      this.replaceInvalidTags(5, "ThumbnailOrientation", "Orientation");
      this.replaceInvalidTags(5, "ThumbnailImageLength", "ImageLength");
      this.replaceInvalidTags(5, "ThumbnailImageWidth", "ImageWidth");
      this.replaceInvalidTags(4, "Orientation", "ThumbnailOrientation");
      this.replaceInvalidTags(4, "ImageLength", "ThumbnailImageLength");
      this.replaceInvalidTags(4, "ImageWidth", "ThumbnailImageWidth");
   }

   private int writeExifSegment(ByteOrderedDataOutputStream var1) throws IOException {
      ExifTag[][] var9 = EXIF_TAGS;
      int[] var8 = new int[var9.length];
      int[] var12 = new int[var9.length];
      ExifTag[] var10 = EXIF_POINTER_TAGS;
      int var4 = var10.length;

      int var3;
      for(var3 = 0; var3 < var4; ++var3) {
         this.removeAttribute(var10[var3].name);
      }

      if (this.mHasThumbnail) {
         if (this.mHasThumbnailStrips) {
            this.removeAttribute("StripOffsets");
            this.removeAttribute("StripByteCounts");
         } else {
            this.removeAttribute("JPEGInterchangeFormat");
            this.removeAttribute("JPEGInterchangeFormatLength");
         }
      }

      int var5;
      Map.Entry var14;
      for(var3 = 0; var3 < EXIF_TAGS.length; ++var3) {
         Object[] var11 = this.mAttributes[var3].entrySet().toArray();
         var5 = var11.length;

         for(var4 = 0; var4 < var5; ++var4) {
            var14 = (Map.Entry)var11[var4];
            if (var14.getValue() == null) {
               this.mAttributes[var3].remove(var14.getKey());
            }
         }
      }

      if (!this.mAttributes[1].isEmpty()) {
         this.mAttributes[0].put(EXIF_POINTER_TAGS[1].name, ExifInterface.ExifAttribute.createULong(0L, this.mExifByteOrder));
      }

      if (!this.mAttributes[2].isEmpty()) {
         this.mAttributes[0].put(EXIF_POINTER_TAGS[2].name, ExifInterface.ExifAttribute.createULong(0L, this.mExifByteOrder));
      }

      if (!this.mAttributes[3].isEmpty()) {
         this.mAttributes[1].put(EXIF_POINTER_TAGS[3].name, ExifInterface.ExifAttribute.createULong(0L, this.mExifByteOrder));
      }

      if (this.mHasThumbnail) {
         if (this.mHasThumbnailStrips) {
            this.mAttributes[4].put("StripOffsets", ExifInterface.ExifAttribute.createUShort(0, this.mExifByteOrder));
            this.mAttributes[4].put("StripByteCounts", ExifInterface.ExifAttribute.createUShort(this.mThumbnailLength, this.mExifByteOrder));
         } else {
            this.mAttributes[4].put("JPEGInterchangeFormat", ExifInterface.ExifAttribute.createULong(0L, this.mExifByteOrder));
            this.mAttributes[4].put("JPEGInterchangeFormatLength", ExifInterface.ExifAttribute.createULong((long)this.mThumbnailLength, this.mExifByteOrder));
         }
      }

      for(var3 = 0; var3 < EXIF_TAGS.length; ++var3) {
         Iterator var15 = this.mAttributes[var3].entrySet().iterator();
         var4 = 0;

         while(var15.hasNext()) {
            var5 = ((ExifAttribute)((Map.Entry)var15.next()).getValue()).size();
            if (var5 > 4) {
               var4 += var5;
            }
         }

         var12[var3] += var4;
      }

      var3 = 8;

      for(var4 = 0; var4 < EXIF_TAGS.length; var3 = var5) {
         var5 = var3;
         if (!this.mAttributes[var4].isEmpty()) {
            var8[var4] = var3;
            var5 = var3 + this.mAttributes[var4].size() * 12 + 2 + 4 + var12[var4];
         }

         ++var4;
      }

      var4 = var3;
      if (this.mHasThumbnail) {
         if (this.mHasThumbnailStrips) {
            this.mAttributes[4].put("StripOffsets", ExifInterface.ExifAttribute.createUShort(var3, this.mExifByteOrder));
         } else {
            this.mAttributes[4].put("JPEGInterchangeFormat", ExifInterface.ExifAttribute.createULong((long)var3, this.mExifByteOrder));
         }

         this.mThumbnailOffset = var3;
         var4 = var3 + this.mThumbnailLength;
      }

      var3 = var4;
      if (this.mMimeType == 4) {
         var3 = var4 + 8;
      }

      if (DEBUG) {
         for(var4 = 0; var4 < EXIF_TAGS.length; ++var4) {
            Log.d("ExifInterface", String.format("index: %d, offsets: %d, tag count: %d, data sizes: %d, total size: %d", var4, var8[var4], this.mAttributes[var4].size(), var12[var4], var3));
         }
      }

      if (!this.mAttributes[1].isEmpty()) {
         this.mAttributes[0].put(EXIF_POINTER_TAGS[1].name, ExifInterface.ExifAttribute.createULong((long)var8[1], this.mExifByteOrder));
      }

      if (!this.mAttributes[2].isEmpty()) {
         this.mAttributes[0].put(EXIF_POINTER_TAGS[2].name, ExifInterface.ExifAttribute.createULong((long)var8[2], this.mExifByteOrder));
      }

      if (!this.mAttributes[3].isEmpty()) {
         this.mAttributes[1].put(EXIF_POINTER_TAGS[3].name, ExifInterface.ExifAttribute.createULong((long)var8[3], this.mExifByteOrder));
      }

      var4 = this.mMimeType;
      if (var4 != 4) {
         if (var4 != 13) {
            if (var4 == 14) {
               var1.write(WEBP_CHUNK_TYPE_EXIF);
               var1.writeInt(var3);
            }
         } else {
            var1.writeInt(var3);
            var1.write(PNG_CHUNK_TYPE_EXIF);
         }
      } else {
         var1.writeUnsignedShort(var3);
         var1.write(IDENTIFIER_EXIF_APP1);
      }

      short var2;
      if (this.mExifByteOrder == ByteOrder.BIG_ENDIAN) {
         var2 = 19789;
      } else {
         var2 = 18761;
      }

      var1.writeShort(var2);
      var1.setByteOrder(this.mExifByteOrder);
      var1.writeUnsignedShort(42);
      var1.writeUnsignedInt(8L);

      for(var4 = 0; var4 < EXIF_TAGS.length; ++var4) {
         if (!this.mAttributes[var4].isEmpty()) {
            var1.writeUnsignedShort(this.mAttributes[var4].size());
            var5 = var8[var4] + 2 + this.mAttributes[var4].size() * 12 + 4;

            int var6;
            Iterator var13;
            ExifAttribute var16;
            for(var13 = this.mAttributes[var4].entrySet().iterator(); var13.hasNext(); var5 = var6) {
               var14 = (Map.Entry)var13.next();
               var6 = ((ExifTag)sExifTagMapsForWriting[var4].get(var14.getKey())).number;
               var16 = (ExifAttribute)var14.getValue();
               int var7 = var16.size();
               var1.writeUnsignedShort(var6);
               var1.writeUnsignedShort(var16.format);
               var1.writeInt(var16.numberOfComponents);
               if (var7 > 4) {
                  var1.writeUnsignedInt((long)var5);
                  var6 = var5 + var7;
               } else {
                  var1.write(var16.bytes);
                  var6 = var5;
                  if (var7 < 4) {
                     while(true) {
                        var6 = var5;
                        if (var7 >= 4) {
                           break;
                        }

                        var1.writeByte(0);
                        ++var7;
                     }
                  }
               }
            }

            if (var4 == 0 && !this.mAttributes[4].isEmpty()) {
               var1.writeUnsignedInt((long)var8[4]);
            } else {
               var1.writeUnsignedInt(0L);
            }

            var13 = this.mAttributes[var4].entrySet().iterator();

            while(var13.hasNext()) {
               var16 = (ExifAttribute)((Map.Entry)var13.next()).getValue();
               if (var16.bytes.length > 4) {
                  var1.write(var16.bytes, 0, var16.bytes.length);
               }
            }
         }
      }

      if (this.mHasThumbnail) {
         var1.write(this.getThumbnailBytes());
      }

      if (this.mMimeType == 14 && var3 % 2 == 1) {
         var1.writeByte(0);
      }

      var1.setByteOrder(ByteOrder.BIG_ENDIAN);
      return var3;
   }

   public void flipHorizontally() {
      byte var1 = 1;
      switch (this.getAttributeInt("Orientation", 1)) {
         case 1:
            var1 = 2;
         case 2:
            break;
         case 3:
            var1 = 4;
            break;
         case 4:
            var1 = 3;
            break;
         case 5:
            var1 = 6;
            break;
         case 6:
            var1 = 5;
            break;
         case 7:
            var1 = 8;
            break;
         case 8:
            var1 = 7;
            break;
         default:
            var1 = 0;
      }

      this.setAttribute("Orientation", Integer.toString(var1));
   }

   public void flipVertically() {
      byte var1 = 1;
      switch (this.getAttributeInt("Orientation", 1)) {
         case 1:
            var1 = 4;
            break;
         case 2:
            var1 = 3;
            break;
         case 3:
            var1 = 2;
         case 4:
            break;
         case 5:
            var1 = 8;
            break;
         case 6:
            var1 = 7;
            break;
         case 7:
            var1 = 6;
            break;
         case 8:
            var1 = 5;
            break;
         default:
            var1 = 0;
      }

      this.setAttribute("Orientation", Integer.toString(var1));
   }

   public double getAltitude(double var1) {
      double var3 = this.getAttributeDouble("GPSAltitude", -1.0);
      byte var5 = -1;
      int var6 = this.getAttributeInt("GPSAltitudeRef", -1);
      if (var3 >= 0.0 && var6 >= 0) {
         if (var6 != 1) {
            var5 = 1;
         }

         return var3 * (double)var5;
      } else {
         return var1;
      }
   }

   public String getAttribute(String var1) {
      Objects.requireNonNull(var1, "tag shouldn't be null");
      ExifAttribute var2 = this.getExifAttribute(var1);
      if (var2 != null) {
         if (!sTagSetForCompatibility.contains(var1)) {
            return var2.getStringValue(this.mExifByteOrder);
         }

         if (var1.equals("GPSTimeStamp")) {
            StringBuilder var4;
            if (var2.format != 5 && var2.format != 10) {
               var4 = new StringBuilder();
               var4.append("GPS Timestamp format is not rational. format=");
               var4.append(var2.format);
               Log.w("ExifInterface", var4.toString());
               return null;
            }

            Rational[] var5 = (Rational[])var2.getValue(this.mExifByteOrder);
            if (var5 != null && var5.length == 3) {
               return String.format("%02d:%02d:%02d", (int)((float)var5[0].numerator / (float)var5[0].denominator), (int)((float)var5[1].numerator / (float)var5[1].denominator), (int)((float)var5[2].numerator / (float)var5[2].denominator));
            }

            var4 = new StringBuilder();
            var4.append("Invalid GPS Timestamp array. array=");
            var4.append(Arrays.toString(var5));
            Log.w("ExifInterface", var4.toString());
            return null;
         }

         try {
            var1 = Double.toString(var2.getDoubleValue(this.mExifByteOrder));
            return var1;
         } catch (NumberFormatException var3) {
         }
      }

      return null;
   }

   public byte[] getAttributeBytes(String var1) {
      Objects.requireNonNull(var1, "tag shouldn't be null");
      ExifAttribute var2 = this.getExifAttribute(var1);
      return var2 != null ? var2.bytes : null;
   }

   public double getAttributeDouble(String var1, double var2) {
      Objects.requireNonNull(var1, "tag shouldn't be null");
      ExifAttribute var7 = this.getExifAttribute(var1);
      if (var7 == null) {
         return var2;
      } else {
         try {
            double var4 = var7.getDoubleValue(this.mExifByteOrder);
            return var4;
         } catch (NumberFormatException var6) {
            return var2;
         }
      }
   }

   public int getAttributeInt(String var1, int var2) {
      Objects.requireNonNull(var1, "tag shouldn't be null");
      ExifAttribute var5 = this.getExifAttribute(var1);
      if (var5 == null) {
         return var2;
      } else {
         try {
            int var3 = var5.getIntValue(this.mExifByteOrder);
            return var3;
         } catch (NumberFormatException var4) {
            return var2;
         }
      }
   }

   public long[] getAttributeRange(String var1) {
      Objects.requireNonNull(var1, "tag shouldn't be null");
      if (!this.mModified) {
         ExifAttribute var2 = this.getExifAttribute(var1);
         return var2 != null ? new long[]{var2.bytesOffset, (long)var2.bytes.length} : null;
      } else {
         throw new IllegalStateException("The underlying file has been modified since being parsed");
      }
   }

   public Long getDateTime() {
      return parseDateTime(this.getAttribute("DateTime"), this.getAttribute("SubSecTime"), this.getAttribute("OffsetTime"));
   }

   public Long getDateTimeDigitized() {
      return parseDateTime(this.getAttribute("DateTimeDigitized"), this.getAttribute("SubSecTimeDigitized"), this.getAttribute("OffsetTimeDigitized"));
   }

   public Long getDateTimeOriginal() {
      return parseDateTime(this.getAttribute("DateTimeOriginal"), this.getAttribute("SubSecTimeOriginal"), this.getAttribute("OffsetTimeOriginal"));
   }

   public Long getGpsDateTime() {
      String var3 = this.getAttribute("GPSDateStamp");
      String var4 = this.getAttribute("GPSTimeStamp");
      if (var3 != null && var4 != null) {
         Pattern var5 = NON_ZERO_TIME_PATTERN;
         if (var5.matcher(var3).matches() || var5.matcher(var4).matches()) {
            StringBuilder var12 = new StringBuilder();
            var12.append(var3);
            var12.append(' ');
            var12.append(var4);
            String var6 = var12.toString();
            ParsePosition var13 = new ParsePosition(0);

            boolean var10001;
            Date var11;
            try {
               var11 = sFormatterPrimary.parse(var6, var13);
            } catch (IllegalArgumentException var9) {
               var10001 = false;
               return null;
            }

            Date var10 = var11;
            if (var11 == null) {
               try {
                  var11 = sFormatterSecondary.parse(var6, var13);
               } catch (IllegalArgumentException var8) {
                  var10001 = false;
                  return null;
               }

               var10 = var11;
               if (var11 == null) {
                  return null;
               }
            }

            long var1;
            try {
               var1 = var10.getTime();
            } catch (IllegalArgumentException var7) {
               var10001 = false;
               return null;
            }

            return var1;
         }
      }

      return null;
   }

   @Deprecated
   public boolean getLatLong(float[] var1) {
      double[] var2 = this.getLatLong();
      if (var2 == null) {
         return false;
      } else {
         var1[0] = (float)var2[0];
         var1[1] = (float)var2[1];
         return true;
      }
   }

   public double[] getLatLong() {
      String var7 = this.getAttribute("GPSLatitude");
      String var8 = this.getAttribute("GPSLatitudeRef");
      String var5 = this.getAttribute("GPSLongitude");
      String var6 = this.getAttribute("GPSLongitudeRef");
      if (var7 != null && var8 != null && var5 != null && var6 != null) {
         double var1;
         double var3;
         try {
            var3 = convertRationalLatLonToDouble(var7, var8);
            var1 = convertRationalLatLonToDouble(var5, var6);
         } catch (IllegalArgumentException var10) {
            StringBuilder var9 = new StringBuilder();
            var9.append("Latitude/longitude values are not parsable. ");
            var9.append(String.format("latValue=%s, latRef=%s, lngValue=%s, lngRef=%s", var7, var8, var5, var6));
            Log.w("ExifInterface", var9.toString());
            return null;
         }

         return new double[]{var3, var1};
      } else {
         return null;
      }
   }

   public int getRotationDegrees() {
      switch (this.getAttributeInt("Orientation", 1)) {
         case 3:
         case 4:
            return 180;
         case 5:
         case 8:
            return 270;
         case 6:
         case 7:
            return 90;
         default:
            return 0;
      }
   }

   public byte[] getThumbnail() {
      int var1 = this.mThumbnailCompression;
      return var1 != 6 && var1 != 7 ? null : this.getThumbnailBytes();
   }

   public Bitmap getThumbnailBitmap() {
      if (!this.mHasThumbnail) {
         return null;
      } else {
         if (this.mThumbnailBytes == null) {
            this.mThumbnailBytes = this.getThumbnailBytes();
         }

         int var1 = this.mThumbnailCompression;
         if (var1 != 6 && var1 != 7) {
            if (var1 == 1) {
               int var2 = this.mThumbnailBytes.length / 3;
               int[] var4 = new int[var2];

               for(var1 = 0; var1 < var2; ++var1) {
                  byte[] var5 = this.mThumbnailBytes;
                  int var3 = var1 * 3;
                  var4[var1] = (var5[var3] << 16) + 0 + (var5[var3 + 1] << 8) + var5[var3 + 2];
               }

               ExifAttribute var6 = (ExifAttribute)this.mAttributes[4].get("ThumbnailImageLength");
               ExifAttribute var7 = (ExifAttribute)this.mAttributes[4].get("ThumbnailImageWidth");
               if (var6 != null && var7 != null) {
                  var1 = var6.getIntValue(this.mExifByteOrder);
                  return Bitmap.createBitmap(var4, var7.getIntValue(this.mExifByteOrder), var1, Config.ARGB_8888);
               }
            }

            return null;
         } else {
            return BitmapFactory.decodeByteArray(this.mThumbnailBytes, 0, this.mThumbnailLength);
         }
      }
   }

   public byte[] getThumbnailBytes() {
      // $FF: Couldn't be decompiled
   }

   public long[] getThumbnailRange() {
      if (!this.mModified) {
         if (this.mHasThumbnail) {
            return this.mHasThumbnailStrips && !this.mAreThumbnailStripsConsecutive ? null : new long[]{(long)(this.mThumbnailOffset + this.mOffsetToExifData), (long)this.mThumbnailLength};
         } else {
            return null;
         }
      } else {
         throw new IllegalStateException("The underlying file has been modified since being parsed");
      }
   }

   public boolean hasAttribute(String var1) {
      boolean var2;
      if (this.getExifAttribute(var1) != null) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   public boolean hasThumbnail() {
      return this.mHasThumbnail;
   }

   public boolean isFlipped() {
      int var1 = this.getAttributeInt("Orientation", 1);
      return var1 == 2 || var1 == 7 || var1 == 4 || var1 == 5;
   }

   public boolean isThumbnailCompressed() {
      if (!this.mHasThumbnail) {
         return false;
      } else {
         int var1 = this.mThumbnailCompression;
         return var1 == 6 || var1 == 7;
      }
   }

   public void resetOrientation() {
      this.setAttribute("Orientation", Integer.toString(1));
   }

   public void rotate(int var1) {
      if (var1 % 90 == 0) {
         int var5 = this.getAttributeInt("Orientation", 1);
         List var7 = ROTATION_ORDER;
         boolean var6 = var7.contains(var5);
         int var3 = 0;
         byte var4 = 0;
         int var2 = 0;
         byte var8;
         if (var6) {
            var3 = (var7.indexOf(var5) + var1 / 90) % 4;
            var8 = (byte)var2;
            if (var3 < 0) {
               var8 = 4;
            }

            var2 = (Integer)var7.get(var3 + var8);
         } else {
            var7 = FLIPPED_ROTATION_ORDER;
            var2 = var4;
            if (var7.contains(var5)) {
               var2 = (var7.indexOf(var5) + var1 / 90) % 4;
               var8 = (byte)var3;
               if (var2 < 0) {
                  var8 = 4;
               }

               var2 = (Integer)var7.get(var2 + var8);
            }
         }

         this.setAttribute("Orientation", Integer.toString(var2));
      } else {
         throw new IllegalArgumentException("degree should be a multiple of 90");
      }
   }

   public void saveAttributes() throws IOException {
      // $FF: Couldn't be decompiled
   }

   public void setAltitude(double var1) {
      String var3;
      if (var1 >= 0.0) {
         var3 = "0";
      } else {
         var3 = "1";
      }

      this.setAttribute("GPSAltitude", (new Rational(Math.abs(var1))).toString());
      this.setAttribute("GPSAltitudeRef", var3);
   }

   public void setAttribute(String var1, String var2) {
      String var9;
      label186: {
         Objects.requireNonNull(var1, "tag shouldn't be null");
         if (!"DateTime".equals(var1) && !"DateTimeOriginal".equals(var1)) {
            var9 = var2;
            if (!"DateTimeDigitized".equals(var1)) {
               break label186;
            }
         }

         var9 = var2;
         if (var2 != null) {
            boolean var8 = DATETIME_PRIMARY_FORMAT_PATTERN.matcher(var2).find();
            boolean var7 = DATETIME_SECONDARY_FORMAT_PATTERN.matcher(var2).find();
            if (var2.length() != 19 || !var8 && !var7) {
               StringBuilder var17 = new StringBuilder();
               var17.append("Invalid value for ");
               var17.append(var1);
               var17.append(" : ");
               var17.append(var2);
               Log.w("ExifInterface", var17.toString());
               return;
            }

            var9 = var2;
            if (var7) {
               var9 = var2.replaceAll("-", ":");
            }
         }
      }

      var2 = var1;
      if ("ISOSpeedRatings".equals(var1)) {
         if (DEBUG) {
            Log.d("ExifInterface", "setAttribute: Replacing TAG_ISO_SPEED_RATINGS with TAG_PHOTOGRAPHIC_SENSITIVITY.");
         }

         var2 = "PhotographicSensitivity";
      }

      var1 = var9;
      StringBuilder var20;
      if (var9 != null) {
         var1 = var9;
         if (sTagSetForCompatibility.contains(var2)) {
            StringBuilder var18;
            if (var2.equals("GPSTimeStamp")) {
               Matcher var16 = GPS_TIMESTAMP_PATTERN.matcher(var9);
               if (!var16.find()) {
                  var18 = new StringBuilder();
                  var18.append("Invalid value for ");
                  var18.append(var2);
                  var18.append(" : ");
                  var18.append(var9);
                  Log.w("ExifInterface", var18.toString());
                  return;
               }

               var20 = new StringBuilder();
               var20.append(Integer.parseInt(var16.group(1)));
               var20.append("/1,");
               var20.append(Integer.parseInt(var16.group(2)));
               var20.append("/1,");
               var20.append(Integer.parseInt(var16.group(3)));
               var20.append("/1");
               var1 = var20.toString();
            } else {
               try {
                  double var3 = Double.parseDouble(var9);
                  Rational var19 = new Rational(var3);
                  var1 = var19.toString();
               } catch (NumberFormatException var15) {
                  var18 = new StringBuilder();
                  var18.append("Invalid value for ");
                  var18.append(var2);
                  var18.append(" : ");
                  var18.append(var9);
                  Log.w("ExifInterface", var18.toString());
                  return;
               }
            }
         }
      }

      for(int var6 = 0; var6 < EXIF_TAGS.length; ++var6) {
         if (var6 != 4 || this.mHasThumbnail) {
            ExifTag var14 = (ExifTag)sExifTagMapsForWriting[var6].get(var2);
            if (var14 != null) {
               if (var1 == null) {
                  this.mAttributes[var6].remove(var2);
               } else {
                  Pair var12 = guessDataFormat(var1);
                  int var5;
                  if (var14.primaryFormat != (Integer)var12.first && var14.primaryFormat != (Integer)var12.second) {
                     if (var14.secondaryFormat != -1 && (var14.secondaryFormat == (Integer)var12.first || var14.secondaryFormat == (Integer)var12.second)) {
                        var5 = var14.secondaryFormat;
                     } else {
                        if (var14.primaryFormat != 1 && var14.primaryFormat != 7 && var14.primaryFormat != 2) {
                           if (DEBUG) {
                              StringBuilder var11 = new StringBuilder();
                              var11.append("Given tag (");
                              var11.append(var2);
                              var11.append(") value didn't match with one of expected formats: ");
                              String[] var13 = IFD_FORMAT_NAMES;
                              var11.append(var13[var14.primaryFormat]);
                              var5 = var14.secondaryFormat;
                              String var10 = "";
                              if (var5 == -1) {
                                 var9 = "";
                              } else {
                                 var20 = new StringBuilder();
                                 var20.append(", ");
                                 var20.append(var13[var14.secondaryFormat]);
                                 var9 = var20.toString();
                              }

                              var11.append(var9);
                              var11.append(" (guess: ");
                              var11.append(var13[(Integer)var12.first]);
                              if ((Integer)var12.second == -1) {
                                 var9 = var10;
                              } else {
                                 var20 = new StringBuilder();
                                 var20.append(", ");
                                 var20.append(var13[(Integer)var12.second]);
                                 var9 = var20.toString();
                              }

                              var11.append(var9);
                              var11.append(")");
                              Log.d("ExifInterface", var11.toString());
                           }
                           continue;
                        }

                        var5 = var14.primaryFormat;
                     }
                  } else {
                     var5 = var14.primaryFormat;
                  }

                  Rational[] var22;
                  String[] var23;
                  String[] var24;
                  String[] var26;
                  int[] var27;
                  switch (var5) {
                     case 1:
                        this.mAttributes[var6].put(var2, ExifInterface.ExifAttribute.createByte(var1));
                        break;
                     case 2:
                     case 7:
                        this.mAttributes[var6].put(var2, ExifInterface.ExifAttribute.createString(var1));
                        break;
                     case 3:
                        var23 = var1.split(",", -1);
                        var27 = new int[var23.length];

                        for(var5 = 0; var5 < var23.length; ++var5) {
                           var27[var5] = Integer.parseInt(var23[var5]);
                        }

                        this.mAttributes[var6].put(var2, ExifInterface.ExifAttribute.createUShort(var27, this.mExifByteOrder));
                        break;
                     case 4:
                        var26 = var1.split(",", -1);
                        long[] var25 = new long[var26.length];

                        for(var5 = 0; var5 < var26.length; ++var5) {
                           var25[var5] = Long.parseLong(var26[var5]);
                        }

                        this.mAttributes[var6].put(var2, ExifInterface.ExifAttribute.createULong(var25, this.mExifByteOrder));
                        break;
                     case 5:
                        var26 = var1.split(",", -1);
                        var22 = new Rational[var26.length];

                        for(var5 = 0; var5 < var26.length; ++var5) {
                           var24 = var26[var5].split("/", -1);
                           var22[var5] = new Rational((long)Double.parseDouble(var24[0]), (long)Double.parseDouble(var24[1]));
                        }

                        this.mAttributes[var6].put(var2, ExifInterface.ExifAttribute.createURational(var22, this.mExifByteOrder));
                        break;
                     case 6:
                     case 8:
                     case 11:
                     default:
                        if (DEBUG) {
                           var20 = new StringBuilder();
                           var20.append("Data format isn't one of expected formats: ");
                           var20.append(var5);
                           Log.d("ExifInterface", var20.toString());
                        }
                        break;
                     case 9:
                        var23 = var1.split(",", -1);
                        var27 = new int[var23.length];

                        for(var5 = 0; var5 < var23.length; ++var5) {
                           var27[var5] = Integer.parseInt(var23[var5]);
                        }

                        this.mAttributes[var6].put(var2, ExifInterface.ExifAttribute.createSLong(var27, this.mExifByteOrder));
                        break;
                     case 10:
                        var26 = var1.split(",", -1);
                        var22 = new Rational[var26.length];

                        for(var5 = 0; var5 < var26.length; ++var5) {
                           var24 = var26[var5].split("/", -1);
                           var22[var5] = new Rational((long)Double.parseDouble(var24[0]), (long)Double.parseDouble(var24[1]));
                        }

                        this.mAttributes[var6].put(var2, ExifInterface.ExifAttribute.createSRational(var22, this.mExifByteOrder));
                        break;
                     case 12:
                        var26 = var1.split(",", -1);
                        double[] var21 = new double[var26.length];

                        for(var5 = 0; var5 < var26.length; ++var5) {
                           var21[var5] = Double.parseDouble(var26[var5]);
                        }

                        this.mAttributes[var6].put(var2, ExifInterface.ExifAttribute.createDouble(var21, this.mExifByteOrder));
                  }
               }
            }
         }
      }

   }

   public void setDateTime(Long var1) {
      Objects.requireNonNull(var1, "Timestamp should not be null.");
      if (var1 < 0L) {
         throw new IllegalArgumentException("Timestamp should a positive value.");
      } else {
         String var3 = Long.toString(var1 % 1000L);

         for(int var2 = var3.length(); var2 < 3; ++var2) {
            StringBuilder var4 = new StringBuilder();
            var4.append("0");
            var4.append(var3);
            var3 = var4.toString();
         }

         this.setAttribute("DateTime", sFormatterPrimary.format(new Date(var1)));
         this.setAttribute("SubSecTime", var3);
      }
   }

   public void setGpsInfo(Location var1) {
      if (var1 != null) {
         this.setAttribute("GPSProcessingMethod", var1.getProvider());
         this.setLatLong(var1.getLatitude(), var1.getLongitude());
         this.setAltitude(var1.getAltitude());
         this.setAttribute("GPSSpeedRef", "K");
         this.setAttribute("GPSSpeed", (new Rational((double)(var1.getSpeed() * (float)TimeUnit.HOURS.toSeconds(1L) / 1000.0F))).toString());
         String[] var2 = sFormatterPrimary.format(new Date(var1.getTime())).split("\\s+", -1);
         this.setAttribute("GPSDateStamp", var2[0]);
         this.setAttribute("GPSTimeStamp", var2[1]);
      }
   }

   public void setLatLong(double var1, double var3) {
      StringBuilder var5;
      if (!(var1 < -90.0) && !(var1 > 90.0) && !Double.isNaN(var1)) {
         if (!(var3 < -180.0) && !(var3 > 180.0) && !Double.isNaN(var3)) {
            String var6;
            if (var1 >= 0.0) {
               var6 = "N";
            } else {
               var6 = "S";
            }

            this.setAttribute("GPSLatitudeRef", var6);
            this.setAttribute("GPSLatitude", this.convertDecimalDegree(Math.abs(var1)));
            if (var3 >= 0.0) {
               var6 = "E";
            } else {
               var6 = "W";
            }

            this.setAttribute("GPSLongitudeRef", var6);
            this.setAttribute("GPSLongitude", this.convertDecimalDegree(Math.abs(var3)));
         } else {
            var5 = new StringBuilder();
            var5.append("Longitude value ");
            var5.append(var3);
            var5.append(" is not valid.");
            throw new IllegalArgumentException(var5.toString());
         }
      } else {
         var5 = new StringBuilder();
         var5.append("Latitude value ");
         var5.append(var1);
         var5.append(" is not valid.");
         throw new IllegalArgumentException(var5.toString());
      }
   }

   private static class ByteOrderedDataInputStream extends InputStream implements DataInput {
      private static final ByteOrder BIG_ENDIAN;
      private static final ByteOrder LITTLE_ENDIAN;
      private ByteOrder mByteOrder;
      final DataInputStream mDataInputStream;
      int mPosition;
      private byte[] mSkipBuffer;

      static {
         LITTLE_ENDIAN = ByteOrder.LITTLE_ENDIAN;
         BIG_ENDIAN = ByteOrder.BIG_ENDIAN;
      }

      ByteOrderedDataInputStream(InputStream var1) throws IOException {
         this(var1, ByteOrder.BIG_ENDIAN);
      }

      ByteOrderedDataInputStream(InputStream var1, ByteOrder var2) throws IOException {
         this.mByteOrder = ByteOrder.BIG_ENDIAN;
         DataInputStream var3 = new DataInputStream(var1);
         this.mDataInputStream = var3;
         var3.mark(0);
         this.mPosition = 0;
         this.mByteOrder = var2;
      }

      ByteOrderedDataInputStream(byte[] var1) throws IOException {
         this(new ByteArrayInputStream(var1), ByteOrder.BIG_ENDIAN);
      }

      public int available() throws IOException {
         return this.mDataInputStream.available();
      }

      public void mark(int var1) {
         throw new UnsupportedOperationException("Mark is currently unsupported");
      }

      public int position() {
         return this.mPosition;
      }

      public int read() throws IOException {
         ++this.mPosition;
         return this.mDataInputStream.read();
      }

      public int read(byte[] var1, int var2, int var3) throws IOException {
         var2 = this.mDataInputStream.read(var1, var2, var3);
         this.mPosition += var2;
         return var2;
      }

      public boolean readBoolean() throws IOException {
         ++this.mPosition;
         return this.mDataInputStream.readBoolean();
      }

      public byte readByte() throws IOException {
         ++this.mPosition;
         int var1 = this.mDataInputStream.read();
         if (var1 >= 0) {
            return (byte)var1;
         } else {
            throw new EOFException();
         }
      }

      public char readChar() throws IOException {
         this.mPosition += 2;
         return this.mDataInputStream.readChar();
      }

      public double readDouble() throws IOException {
         return Double.longBitsToDouble(this.readLong());
      }

      public float readFloat() throws IOException {
         return Float.intBitsToFloat(this.readInt());
      }

      public void readFully(byte[] var1) throws IOException {
         this.mPosition += var1.length;
         this.mDataInputStream.readFully(var1);
      }

      public void readFully(byte[] var1, int var2, int var3) throws IOException {
         this.mPosition += var3;
         this.mDataInputStream.readFully(var1, var2, var3);
      }

      public int readInt() throws IOException {
         this.mPosition += 4;
         int var3 = this.mDataInputStream.read();
         int var4 = this.mDataInputStream.read();
         int var2 = this.mDataInputStream.read();
         int var1 = this.mDataInputStream.read();
         if ((var3 | var4 | var2 | var1) >= 0) {
            ByteOrder var5 = this.mByteOrder;
            if (var5 == LITTLE_ENDIAN) {
               return (var1 << 24) + (var2 << 16) + (var4 << 8) + var3;
            } else if (var5 == BIG_ENDIAN) {
               return (var3 << 24) + (var4 << 16) + (var2 << 8) + var1;
            } else {
               StringBuilder var6 = new StringBuilder();
               var6.append("Invalid byte order: ");
               var6.append(this.mByteOrder);
               throw new IOException(var6.toString());
            }
         } else {
            throw new EOFException();
         }
      }

      public String readLine() throws IOException {
         Log.d("ExifInterface", "Currently unsupported");
         return null;
      }

      public long readLong() throws IOException {
         this.mPosition += 8;
         int var7 = this.mDataInputStream.read();
         int var8 = this.mDataInputStream.read();
         int var3 = this.mDataInputStream.read();
         int var4 = this.mDataInputStream.read();
         int var2 = this.mDataInputStream.read();
         int var5 = this.mDataInputStream.read();
         int var1 = this.mDataInputStream.read();
         int var6 = this.mDataInputStream.read();
         if ((var7 | var8 | var3 | var4 | var2 | var5 | var1 | var6) >= 0) {
            ByteOrder var9 = this.mByteOrder;
            if (var9 == LITTLE_ENDIAN) {
               return ((long)var6 << 56) + ((long)var1 << 48) + ((long)var5 << 40) + ((long)var2 << 32) + ((long)var4 << 24) + ((long)var3 << 16) + ((long)var8 << 8) + (long)var7;
            } else if (var9 == BIG_ENDIAN) {
               return ((long)var7 << 56) + ((long)var8 << 48) + ((long)var3 << 40) + ((long)var4 << 32) + ((long)var2 << 24) + ((long)var5 << 16) + ((long)var1 << 8) + (long)var6;
            } else {
               StringBuilder var10 = new StringBuilder();
               var10.append("Invalid byte order: ");
               var10.append(this.mByteOrder);
               throw new IOException(var10.toString());
            }
         } else {
            throw new EOFException();
         }
      }

      public short readShort() throws IOException {
         this.mPosition += 2;
         int var2 = this.mDataInputStream.read();
         int var1 = this.mDataInputStream.read();
         if ((var2 | var1) >= 0) {
            ByteOrder var3 = this.mByteOrder;
            if (var3 == LITTLE_ENDIAN) {
               return (short)((var1 << 8) + var2);
            } else if (var3 == BIG_ENDIAN) {
               return (short)((var2 << 8) + var1);
            } else {
               StringBuilder var4 = new StringBuilder();
               var4.append("Invalid byte order: ");
               var4.append(this.mByteOrder);
               throw new IOException(var4.toString());
            }
         } else {
            throw new EOFException();
         }
      }

      public String readUTF() throws IOException {
         this.mPosition += 2;
         return this.mDataInputStream.readUTF();
      }

      public int readUnsignedByte() throws IOException {
         ++this.mPosition;
         return this.mDataInputStream.readUnsignedByte();
      }

      public long readUnsignedInt() throws IOException {
         return (long)this.readInt() & 4294967295L;
      }

      public int readUnsignedShort() throws IOException {
         this.mPosition += 2;
         int var1 = this.mDataInputStream.read();
         int var2 = this.mDataInputStream.read();
         if ((var1 | var2) >= 0) {
            ByteOrder var3 = this.mByteOrder;
            if (var3 == LITTLE_ENDIAN) {
               return (var2 << 8) + var1;
            } else if (var3 == BIG_ENDIAN) {
               return (var1 << 8) + var2;
            } else {
               StringBuilder var4 = new StringBuilder();
               var4.append("Invalid byte order: ");
               var4.append(this.mByteOrder);
               throw new IOException(var4.toString());
            }
         } else {
            throw new EOFException();
         }
      }

      public void reset() {
         throw new UnsupportedOperationException("Reset is currently unsupported");
      }

      public void setByteOrder(ByteOrder var1) {
         this.mByteOrder = var1;
      }

      public int skipBytes(int var1) throws IOException {
         throw new UnsupportedOperationException("skipBytes is currently unsupported");
      }

      public void skipFully(int var1) throws IOException {
         int var2;
         int var3;
         for(var2 = 0; var2 < var1; var2 += var3) {
            DataInputStream var6 = this.mDataInputStream;
            int var5 = var1 - var2;
            int var4 = (int)var6.skip((long)var5);
            var3 = var4;
            if (var4 <= 0) {
               if (this.mSkipBuffer == null) {
                  this.mSkipBuffer = new byte[8192];
               }

               var3 = Math.min(8192, var5);
               var3 = this.mDataInputStream.read(this.mSkipBuffer, 0, var3);
               if (var3 == -1) {
                  StringBuilder var7 = new StringBuilder();
                  var7.append("Reached EOF while skipping ");
                  var7.append(var1);
                  var7.append(" bytes.");
                  throw new EOFException(var7.toString());
               }
            }
         }

         this.mPosition += var2;
      }
   }

   private static class ByteOrderedDataOutputStream extends FilterOutputStream {
      private ByteOrder mByteOrder;
      final OutputStream mOutputStream;

      public ByteOrderedDataOutputStream(OutputStream var1, ByteOrder var2) {
         super(var1);
         this.mOutputStream = var1;
         this.mByteOrder = var2;
      }

      public void setByteOrder(ByteOrder var1) {
         this.mByteOrder = var1;
      }

      public void write(byte[] var1) throws IOException {
         this.mOutputStream.write(var1);
      }

      public void write(byte[] var1, int var2, int var3) throws IOException {
         this.mOutputStream.write(var1, var2, var3);
      }

      public void writeByte(int var1) throws IOException {
         this.mOutputStream.write(var1);
      }

      public void writeInt(int var1) throws IOException {
         if (this.mByteOrder == ByteOrder.LITTLE_ENDIAN) {
            this.mOutputStream.write(var1 >>> 0 & 255);
            this.mOutputStream.write(var1 >>> 8 & 255);
            this.mOutputStream.write(var1 >>> 16 & 255);
            this.mOutputStream.write(var1 >>> 24 & 255);
         } else if (this.mByteOrder == ByteOrder.BIG_ENDIAN) {
            this.mOutputStream.write(var1 >>> 24 & 255);
            this.mOutputStream.write(var1 >>> 16 & 255);
            this.mOutputStream.write(var1 >>> 8 & 255);
            this.mOutputStream.write(var1 >>> 0 & 255);
         }

      }

      public void writeShort(short var1) throws IOException {
         if (this.mByteOrder == ByteOrder.LITTLE_ENDIAN) {
            this.mOutputStream.write(var1 >>> 0 & 255);
            this.mOutputStream.write(var1 >>> 8 & 255);
         } else if (this.mByteOrder == ByteOrder.BIG_ENDIAN) {
            this.mOutputStream.write(var1 >>> 8 & 255);
            this.mOutputStream.write(var1 >>> 0 & 255);
         }

      }

      public void writeUnsignedInt(long var1) throws IOException {
         this.writeInt((int)var1);
      }

      public void writeUnsignedShort(int var1) throws IOException {
         this.writeShort((short)var1);
      }
   }

   private static class ExifAttribute {
      public static final long BYTES_OFFSET_UNKNOWN = -1L;
      public final byte[] bytes;
      public final long bytesOffset;
      public final int format;
      public final int numberOfComponents;

      ExifAttribute(int var1, int var2, long var3, byte[] var5) {
         this.format = var1;
         this.numberOfComponents = var2;
         this.bytesOffset = var3;
         this.bytes = var5;
      }

      ExifAttribute(int var1, int var2, byte[] var3) {
         this(var1, var2, -1L, var3);
      }

      public static ExifAttribute createByte(String var0) {
         if (var0.length() == 1 && var0.charAt(0) >= '0' && var0.charAt(0) <= '1') {
            return new ExifAttribute(1, 1, new byte[]{(byte)(var0.charAt(0) - 48)});
         } else {
            byte[] var1 = var0.getBytes(ExifInterface.ASCII);
            return new ExifAttribute(1, var1.length, var1);
         }
      }

      public static ExifAttribute createDouble(double var0, ByteOrder var2) {
         return createDouble(new double[]{var0}, var2);
      }

      public static ExifAttribute createDouble(double[] var0, ByteOrder var1) {
         ByteBuffer var4 = ByteBuffer.wrap(new byte[ExifInterface.IFD_FORMAT_BYTES_PER_FORMAT[12] * var0.length]);
         var4.order(var1);
         int var3 = var0.length;

         for(int var2 = 0; var2 < var3; ++var2) {
            var4.putDouble(var0[var2]);
         }

         return new ExifAttribute(12, var0.length, var4.array());
      }

      public static ExifAttribute createSLong(int var0, ByteOrder var1) {
         return createSLong(new int[]{var0}, var1);
      }

      public static ExifAttribute createSLong(int[] var0, ByteOrder var1) {
         ByteBuffer var4 = ByteBuffer.wrap(new byte[ExifInterface.IFD_FORMAT_BYTES_PER_FORMAT[9] * var0.length]);
         var4.order(var1);
         int var3 = var0.length;

         for(int var2 = 0; var2 < var3; ++var2) {
            var4.putInt(var0[var2]);
         }

         return new ExifAttribute(9, var0.length, var4.array());
      }

      public static ExifAttribute createSRational(Rational var0, ByteOrder var1) {
         return createSRational(new Rational[]{var0}, var1);
      }

      public static ExifAttribute createSRational(Rational[] var0, ByteOrder var1) {
         ByteBuffer var4 = ByteBuffer.wrap(new byte[ExifInterface.IFD_FORMAT_BYTES_PER_FORMAT[10] * var0.length]);
         var4.order(var1);
         int var3 = var0.length;

         for(int var2 = 0; var2 < var3; ++var2) {
            Rational var5 = var0[var2];
            var4.putInt((int)var5.numerator);
            var4.putInt((int)var5.denominator);
         }

         return new ExifAttribute(10, var0.length, var4.array());
      }

      public static ExifAttribute createString(String var0) {
         StringBuilder var1 = new StringBuilder();
         var1.append(var0);
         var1.append('\u0000');
         byte[] var2 = var1.toString().getBytes(ExifInterface.ASCII);
         return new ExifAttribute(2, var2.length, var2);
      }

      public static ExifAttribute createULong(long var0, ByteOrder var2) {
         return createULong(new long[]{var0}, var2);
      }

      public static ExifAttribute createULong(long[] var0, ByteOrder var1) {
         ByteBuffer var4 = ByteBuffer.wrap(new byte[ExifInterface.IFD_FORMAT_BYTES_PER_FORMAT[4] * var0.length]);
         var4.order(var1);
         int var3 = var0.length;

         for(int var2 = 0; var2 < var3; ++var2) {
            var4.putInt((int)var0[var2]);
         }

         return new ExifAttribute(4, var0.length, var4.array());
      }

      public static ExifAttribute createURational(Rational var0, ByteOrder var1) {
         return createURational(new Rational[]{var0}, var1);
      }

      public static ExifAttribute createURational(Rational[] var0, ByteOrder var1) {
         ByteBuffer var4 = ByteBuffer.wrap(new byte[ExifInterface.IFD_FORMAT_BYTES_PER_FORMAT[5] * var0.length]);
         var4.order(var1);
         int var3 = var0.length;

         for(int var2 = 0; var2 < var3; ++var2) {
            Rational var5 = var0[var2];
            var4.putInt((int)var5.numerator);
            var4.putInt((int)var5.denominator);
         }

         return new ExifAttribute(5, var0.length, var4.array());
      }

      public static ExifAttribute createUShort(int var0, ByteOrder var1) {
         return createUShort(new int[]{var0}, var1);
      }

      public static ExifAttribute createUShort(int[] var0, ByteOrder var1) {
         ByteBuffer var4 = ByteBuffer.wrap(new byte[ExifInterface.IFD_FORMAT_BYTES_PER_FORMAT[3] * var0.length]);
         var4.order(var1);
         int var3 = var0.length;

         for(int var2 = 0; var2 < var3; ++var2) {
            var4.putShort((short)var0[var2]);
         }

         return new ExifAttribute(3, var0.length, var4.array());
      }

      public double getDoubleValue(ByteOrder var1) {
         Object var2 = this.getValue(var1);
         if (var2 != null) {
            if (var2 instanceof String) {
               return Double.parseDouble((String)var2);
            } else if (var2 instanceof long[]) {
               long[] var6 = (long[])var2;
               if (var6.length == 1) {
                  return (double)var6[0];
               } else {
                  throw new NumberFormatException("There are more than one component");
               }
            } else if (var2 instanceof int[]) {
               int[] var5 = (int[])var2;
               if (var5.length == 1) {
                  return (double)var5[0];
               } else {
                  throw new NumberFormatException("There are more than one component");
               }
            } else if (var2 instanceof double[]) {
               double[] var4 = (double[])var2;
               if (var4.length == 1) {
                  return var4[0];
               } else {
                  throw new NumberFormatException("There are more than one component");
               }
            } else if (var2 instanceof Rational[]) {
               Rational[] var3 = (Rational[])var2;
               if (var3.length == 1) {
                  return var3[0].calculate();
               } else {
                  throw new NumberFormatException("There are more than one component");
               }
            } else {
               throw new NumberFormatException("Couldn't find a double value");
            }
         } else {
            throw new NumberFormatException("NULL can't be converted to a double value");
         }
      }

      public int getIntValue(ByteOrder var1) {
         Object var2 = this.getValue(var1);
         if (var2 != null) {
            if (var2 instanceof String) {
               return Integer.parseInt((String)var2);
            } else if (var2 instanceof long[]) {
               long[] var4 = (long[])var2;
               if (var4.length == 1) {
                  return (int)var4[0];
               } else {
                  throw new NumberFormatException("There are more than one component");
               }
            } else if (var2 instanceof int[]) {
               int[] var3 = (int[])var2;
               if (var3.length == 1) {
                  return var3[0];
               } else {
                  throw new NumberFormatException("There are more than one component");
               }
            } else {
               throw new NumberFormatException("Couldn't find a integer value");
            }
         } else {
            throw new NumberFormatException("NULL can't be converted to a integer value");
         }
      }

      public String getStringValue(ByteOrder var1) {
         Object var7 = this.getValue(var1);
         if (var7 == null) {
            return null;
         } else if (var7 instanceof String) {
            return (String)var7;
         } else {
            StringBuilder var8 = new StringBuilder();
            boolean var6 = var7 instanceof long[];
            byte var4 = 0;
            byte var5 = 0;
            int var3 = 0;
            int var2 = 0;
            if (var6) {
               long[] var12 = (long[])var7;

               while(var2 < var12.length) {
                  var8.append(var12[var2]);
                  var3 = var2 + 1;
                  var2 = var3;
                  if (var3 != var12.length) {
                     var8.append(",");
                     var2 = var3;
                  }
               }

               return var8.toString();
            } else if (var7 instanceof int[]) {
               int[] var11 = (int[])var7;
               var2 = var4;

               while(var2 < var11.length) {
                  var8.append(var11[var2]);
                  var3 = var2 + 1;
                  var2 = var3;
                  if (var3 != var11.length) {
                     var8.append(",");
                     var2 = var3;
                  }
               }

               return var8.toString();
            } else if (var7 instanceof double[]) {
               double[] var10 = (double[])var7;
               var2 = var5;

               while(var2 < var10.length) {
                  var8.append(var10[var2]);
                  var3 = var2 + 1;
                  var2 = var3;
                  if (var3 != var10.length) {
                     var8.append(",");
                     var2 = var3;
                  }
               }

               return var8.toString();
            } else if (var7 instanceof Rational[]) {
               Rational[] var9 = (Rational[])var7;
               var2 = var3;

               while(var2 < var9.length) {
                  var8.append(var9[var2].numerator);
                  var8.append('/');
                  var8.append(var9[var2].denominator);
                  var3 = var2 + 1;
                  var2 = var3;
                  if (var3 != var9.length) {
                     var8.append(",");
                     var2 = var3;
                  }
               }

               return var8.toString();
            } else {
               return null;
            }
         }
      }

      Object getValue(ByteOrder param1) {
         // $FF: Couldn't be decompiled
      }

      public int size() {
         return ExifInterface.IFD_FORMAT_BYTES_PER_FORMAT[this.format] * this.numberOfComponents;
      }

      public String toString() {
         StringBuilder var1 = new StringBuilder();
         var1.append("(");
         var1.append(ExifInterface.IFD_FORMAT_NAMES[this.format]);
         var1.append(", data length:");
         var1.append(this.bytes.length);
         var1.append(")");
         return var1.toString();
      }
   }

   @Retention(RetentionPolicy.SOURCE)
   public @interface ExifStreamType {
   }

   static class ExifTag {
      public final String name;
      public final int number;
      public final int primaryFormat;
      public final int secondaryFormat;

      ExifTag(String var1, int var2, int var3) {
         this.name = var1;
         this.number = var2;
         this.primaryFormat = var3;
         this.secondaryFormat = -1;
      }

      ExifTag(String var1, int var2, int var3, int var4) {
         this.name = var1;
         this.number = var2;
         this.primaryFormat = var3;
         this.secondaryFormat = var4;
      }

      boolean isFormatCompatible(int var1) {
         int var3 = this.primaryFormat;
         if (var3 != 7 && var1 != 7 && var3 != var1) {
            int var2 = this.secondaryFormat;
            if (var2 != var1) {
               if ((var3 == 4 || var2 == 4) && var1 == 3) {
                  return true;
               }

               if ((var3 == 9 || var2 == 9) && var1 == 8) {
                  return true;
               }

               if ((var3 == 12 || var2 == 12) && var1 == 11) {
                  return true;
               }

               return false;
            }
         }

         return true;
      }
   }

   @Retention(RetentionPolicy.SOURCE)
   public @interface IfdType {
   }

   private static class Rational {
      public final long denominator;
      public final long numerator;

      Rational(double var1) {
         this((long)(var1 * 10000.0), 10000L);
      }

      Rational(long var1, long var3) {
         if (var3 == 0L) {
            this.numerator = 0L;
            this.denominator = 1L;
         } else {
            this.numerator = var1;
            this.denominator = var3;
         }
      }

      public double calculate() {
         return (double)this.numerator / (double)this.denominator;
      }

      public String toString() {
         StringBuilder var1 = new StringBuilder();
         var1.append(this.numerator);
         var1.append("/");
         var1.append(this.denominator);
         return var1.toString();
      }
   }

   private static class SeekableByteOrderedDataInputStream extends ByteOrderedDataInputStream {
      SeekableByteOrderedDataInputStream(InputStream var1) throws IOException {
         super(var1);
         if (var1.markSupported()) {
            this.mDataInputStream.mark(Integer.MAX_VALUE);
         } else {
            throw new IllegalArgumentException("Cannot create SeekableByteOrderedDataInputStream with stream that does not support mark/reset");
         }
      }

      SeekableByteOrderedDataInputStream(byte[] var1) throws IOException {
         super(var1);
         this.mDataInputStream.mark(Integer.MAX_VALUE);
      }

      public void seek(long var1) throws IOException {
         if ((long)this.mPosition > var1) {
            this.mPosition = 0;
            this.mDataInputStream.reset();
         } else {
            var1 -= (long)this.mPosition;
         }

         this.skipFully((int)var1);
      }
   }
}
