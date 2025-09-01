package com.wecom.padbridge.hook

import com.highcapable.yukihookapi.annotation.xposed.InjectYukiHookWithXposed
import com.highcapable.yukihookapi.hook.factory.configs
import com.highcapable.yukihookapi.hook.factory.encase
import com.highcapable.yukihookapi.hook.xposed.proxy.IYukiHookXposedInit
import com.highcapable.yukihookapi.hook.log.YLog

@InjectYukiHookWithXposed
class HookEntry : IYukiHookXposedInit {

    override fun onInit() = configs {
        debugLog {
            tag = "WePadBridge"
        }
    }

    override fun onHook() = encase {
        loadApp("com.tencent.wework") {
            // Hook Application类的getDeviceTypeFromLocal方法
            findClass("com.tencent.wework.foundation.logic.Application").hook {
                injectMember {
                    method {
                        name = "getDeviceTypeFromLocal"
                    }
                    afterHook {
                        result = 131076
                    }
                }
            }
            
            // Hook Application类的isAndroidPad方法
            findClass("com.tencent.wework.foundation.logic.Application").hook {
                injectMember {
                    method {
                        name = "isAndroidPad"
                    }
                    afterHook {
                        result = true
                    }
                }
            }
            
            // Hook WeworkServiceImpl类的isAndroidPad方法
            findClass("com.tencent.wework.foundation.impl.WeworkServiceImpl").hook {
                injectMember {
                    method {
                        name = "isAndroidPad"
                    }
                    afterHook {
                        result = true
                    }
                }
                
                // Hook WeworkServiceImpl类的isAndroidPadNew方法
                injectMember {
                    method {
                        name = "isAndroidPadNew"
                    }
                    afterHook {
                        result = true
                    }
                }
            }
            
            YLog.debug(msg = "WePadBridge hooks applied successfully")
        }
    }
}