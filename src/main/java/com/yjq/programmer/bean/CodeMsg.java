package com.yjq.programmer.bean;

/**
 * 错误码统一处理类，所有的错误码统一定义在这里
 */
public class CodeMsg {

    private Integer code;//错误码

    private String msg;//错误信息

    /**
     * 构造函数私有化即单例模式
     * 该类负责创建自己的对象，同时确保只有单个对象被创建。这个类提供了一种访问其唯一的对象的方式，可以直接访问，不需要实例化该类的对象。
     * @param code
     * @param msg
     */
    private CodeMsg(Integer code, String msg){
        this.code = code;
        this.msg = msg;
    }

    public CodeMsg() {

    }

    public Integer getCode() {
        return code;
    }



    public void setCode(Integer code) {
        this.code = code;
    }



    public String getMsg() {
        return msg;
    }



    public void setMsg(String msg) {
        this.msg = msg;
    }

    //通用错误码定义
    //处理成功消息码
    public static CodeMsg SUCCESS = new CodeMsg(0, "success");
    //通用数据错误码
    public static CodeMsg DATA_ERROR = new CodeMsg(-1, "非法数据！");
    public static CodeMsg VALIDATE_ENTITY_ERROR = new CodeMsg(-2, "");
    public static CodeMsg CAPTCHA_EMPTY = new CodeMsg(-3, "验证码不能为空!");
    public static CodeMsg NO_PERMISSION = new CodeMsg(-4, "您没有当前操作的权限哦！");
    public static CodeMsg CAPTCHA_ERROR = new CodeMsg(-5, "验证码错误！");
    public static CodeMsg USER_SESSION_EXPIRED = new CodeMsg(-6, "还未登录或会话失效，请重新登录！");
    public static CodeMsg UPLOAD_PHOTO_SUFFIX_ERROR = new CodeMsg(-7, "图片格式不正确！");
    public static CodeMsg PHOTO_SURPASS_MAX_SIZE = new CodeMsg(-8, "上传的图片不能超过2MB！");
    public static CodeMsg PHOTO_FORMAT_NOT_CORRECT = new CodeMsg(-9, "上传的图片格式不正确！");
    public static CodeMsg SAVE_FILE_EXCEPTION = new CodeMsg(-10, "保存文件异常！");
    public static CodeMsg FILE_EXPORT_ERROR = new CodeMsg(-11, "文件导出失败！");
    public static CodeMsg SYSTEM_ERROR = new CodeMsg(-12, "系统出现了错误，请联系管理员！");
    public static CodeMsg NO_AUTHORITY = new CodeMsg(-13, "不好意思，您没有权限操作哦！");
    public static CodeMsg CAPTCHA_EXPIRED = new CodeMsg(-14, "验证码已过期，请刷新验证码！");
    public static CodeMsg COMMON_ERROR = new CodeMsg(-15, "");
    public static CodeMsg PHOTO_EMPTY = new CodeMsg(-16, "上传的图片不能为空！");
    public static CodeMsg MUSIC_EMPTY = new CodeMsg(-17, "上传的音乐不能为空！");
    public static CodeMsg MUSIC_SURPASS_MAX_SIZE = new CodeMsg(-18, "上传的音乐不能超过30MB！");
    public static CodeMsg MUSIC_FORMAT_NOT_CORRECT = new CodeMsg(-19, "上传的音乐格式不正确！");


    //用户管理类错误码
    public static CodeMsg USER_ADD_ERROR = new CodeMsg(-1000, "用户信息添加失败，请联系管理员！");
    public static CodeMsg USER_NOT_EXIST  = new CodeMsg(-1001, "该用户不存在！");
    public static CodeMsg USER_EDIT_ERROR = new CodeMsg(-1002, "用户信息编辑失败，请联系管理员！");
    public static CodeMsg USER_DELETE_ERROR = new CodeMsg(-1003, "用户信息删除失败，请联系管理员！");
    public static CodeMsg USERNAME_EXIST = new CodeMsg(-1004, "用户昵称重复，请换一个！");
    public static CodeMsg USERNAME_EMPTY = new CodeMsg(-1005, "用户昵称不能为空！");
    public static CodeMsg PASSWORD_EMPTY = new CodeMsg(-1006, "用户密码不能为空！");
    public static CodeMsg USERNAME_PASSWORD_ERROR = new CodeMsg(-1007, "用户昵称或密码错误！");
    public static CodeMsg REPASSWORD_EMPTY = new CodeMsg(-1008, "确认密码不能为空！");
    public static CodeMsg REPASSWORD_ERROR = new CodeMsg(-1009, "确认密码不一致！");
    public static CodeMsg USER_REGISTER_ERROR = new CodeMsg(-1010, "注册用户失败，请联系管理员！");
    public static CodeMsg USER_NOT_IS_ADMIN = new CodeMsg(-1011, "只有管理员角色才能登录后台系统！");


    //海报管理类错误码
    public static CodeMsg POSTER_ADD_ERROR = new CodeMsg(-2000, "海报信息添加失败，请联系管理员！");
    public static CodeMsg POSTER_EDIT_ERROR = new CodeMsg(-2001, "海报信息编辑失败，请联系管理员！");
    public static CodeMsg POSTER_DELETE_ERROR = new CodeMsg(-2002, "海报信息删除失败，请联系管理员！");
    public static CodeMsg POSTER_OVER_MAX = new CodeMsg(-2003, "海报最多只能添加五张哦！");

    //音乐管理类错误码
    public static CodeMsg MUSIC_ADD_ERROR = new CodeMsg(-3000, "音乐信息添加失败，请联系管理员！");
    public static CodeMsg MUSIC_EDIT_ERROR = new CodeMsg(-3001, "音乐信息编辑失败，请联系管理员！");
    public static CodeMsg MUSIC_DELETE_ERROR = new CodeMsg(-3002, "音乐信息删除失败，请联系管理员！");
    public static CodeMsg MUSIC_NOT_EXIST = new CodeMsg(-3003, "此音乐不存在！");

    //歌词管理类错误码
    public static CodeMsg LYRICS_ADD_ERROR = new CodeMsg(-4000, "歌词信息添加失败，请联系管理员！");
    public static CodeMsg LYRICS_EDIT_ERROR = new CodeMsg(-4001, "歌词信息编辑失败，请联系管理员！");
    public static CodeMsg LYRICS_DELETE_ERROR = new CodeMsg(-4002, "歌词信息删除失败，请联系管理员！");
    public static CodeMsg LYRICS_CONTENT_EXIST = new CodeMsg(-4003, "此音乐在此分此秒已存在歌词！");

    //专辑管理类错误码
    public static CodeMsg ALBUM_ADD_ERROR = new CodeMsg(-5000, "专辑信息添加失败，请联系管理员！");
    public static CodeMsg ALBUM_EDIT_ERROR = new CodeMsg(-5001, "专辑信息编辑失败，请联系管理员！");
    public static CodeMsg ALBUM_DELETE_ERROR = new CodeMsg(-5002, "专辑信息删除失败，请联系管理员！");
    public static CodeMsg ALBUM_CONTENT_EXIST = new CodeMsg(-5003, "此歌手已存在此专辑！");
    public static CodeMsg ALBUM_CATEGORY_ADD_ERROR = new CodeMsg(-5004, "专辑分类信息添加失败，请联系管理员！");
    public static CodeMsg ALBUM_CATEGORY_EDIT_ERROR = new CodeMsg(-5005, "专辑分类信息编辑失败，请联系管理员！");
    public static CodeMsg ALBUM_CATEGORY_DELETE_ERROR = new CodeMsg(-5006, "专辑分类信息删除失败，请联系管理员！");
    public static CodeMsg ALBUM_CATEGORY_EXIST = new CodeMsg(-5007, "此专辑分类已存在！");
    public static CodeMsg ALBUM_NOT_EXIST = new CodeMsg(-5008, "此专辑已不存在！");

    //歌手管理类错误码
    public static CodeMsg SINGER_ADD_ERROR = new CodeMsg(-6000, "歌手信息添加失败，请联系管理员！");
    public static CodeMsg SINGER_EDIT_ERROR = new CodeMsg(-6001, "歌手信息编辑失败，请联系管理员！");
    public static CodeMsg SINGER_DELETE_ERROR = new CodeMsg(-6002, "歌手信息删除失败，请联系管理员！");
    public static CodeMsg SINGER_NAME_EXIST = new CodeMsg(-6003, "此歌手名称已经存在！");
    public static CodeMsg SINGER_NOT_EXIST = new CodeMsg(-6004, "此歌手已不存在！");

    //评论管理类错误码
    public static CodeMsg COMMENT_DELETE_ERROR = new CodeMsg(-7000, "评论信息删除失败，请联系管理员！");
    public static CodeMsg COMMENT_SUBMIT_ERROR = new CodeMsg(-7001, "评论信息发布失败，请联系管理员！");
    public static CodeMsg COMMENT_NOT_EXIST = new CodeMsg(-7002, "此评论信息已不存在！");

    //歌单管理错误码
    public static CodeMsg MUSIC_MENU_ADD_ERROR = new CodeMsg(-8000, "歌单信息添加失败，请联系管理员！");
    public static CodeMsg MUSIC_MENU_EDIT_ERROR = new CodeMsg(-8001, "歌单信息编辑失败，请联系管理员！");
    public static CodeMsg MUSIC_MENU_DELETE_ERROR = new CodeMsg(-8002, "歌单信息删除失败，请联系管理员！");
    public static CodeMsg MUSIC_MENU_NAME_EXIST = new CodeMsg(-8003, "此歌单名称已经存在！");
    public static CodeMsg MUSIC_MENU_ITEM_ADD_ERROR = new CodeMsg(-8004, "添加音乐到歌单失败，请联系管理员！");
    public static CodeMsg MUSIC_MENU_ITEM_EXIST = new CodeMsg(-8005, "此歌单已存在此音乐！");
    public static CodeMsg MUSIC_MENU_NOT_EXIST = new CodeMsg(-8006, "此歌单已不存在！");
    public static CodeMsg MUSIC_MENU_ITEM_DELETE_ERROR = new CodeMsg(-8007, "歌单中音乐信息删除失败，请联系管理员！");

    // 收藏管理错误码
    public static CodeMsg COLLECT_ADD_ERROR = new CodeMsg(-9000, "添加收藏失败，请联系管理员！");
    public static CodeMsg COLLECT_REMOVE_ERROR = new CodeMsg(-9001, "取消收藏失败，请联系管理员！");
    public static CodeMsg COLLECT_NOT_EXIST = new CodeMsg(-9002, "此收藏不存在！");
}
