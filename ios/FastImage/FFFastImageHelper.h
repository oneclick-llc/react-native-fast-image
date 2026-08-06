#import <SDWebImage/SDImageCache.h>
#import <SDWebImage/SDWebImagePrefetcher.h>
#import <SDWebImagePhotosPlugin/SDWebImagePhotosPlugin.h>
#import <SDWebImageVideoCoder/SDWebImageVideoCoder.h>
#import <SDWebImageAVIFCoder/SDImageAVIFCoder.h>
#import <SDWebImageWebPCoder/SDImageWebPCoder.h>
#if !defined(DISABLE_SVG) || DISABLE_SVG == 0
#import <SDWebImageSVGCoder/SDImageSVGCoder.h>
#endif

@interface FFFastImageHelper : NSObject
 // call this from your AppDelegate in order for customizations to work
+ (void)setup:(NSDictionary *)params;
+ (SDImageCache *)primaryCache;
+ (SDImageCache *)secondaryCache;
@end

