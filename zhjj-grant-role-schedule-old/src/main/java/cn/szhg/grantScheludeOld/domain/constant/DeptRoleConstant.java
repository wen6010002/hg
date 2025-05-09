package cn.szhg.grantScheludeOld.domain.constant;

import java.util.*;
import java.util.stream.Stream;

/**
 * 部门和角色对应关系常量
 */
public class DeptRoleConstant {

    /**
     * 深圳海关部门id
     */
    public static final String SHENZHEN_HAIGUAN_DEPT_ID = "a9c326fca8c04e2197ee8b6c6d4d36b1";

    // 部门名称常量
    /**
     * 监察室/信息数据监督科
     */
    public static final String DEPT_JCS_XINXI = "9cbd534cef0240a5a99518492a12fdea";

    /**
     * 监察室/案件管理科
     */
    public static final String DEPT_JCS_ANJIAN = "1d259856dd3d44889c52f886d2e37fe1";

    /**
     * 监察室/派驻监督科
     */
    public static final List<String> DEPT_JCS_PAIZHU = List.of(
            "7f5922558b6a4b6e810ee43ce8db960a", // 派驻监督管理一科
            "6747b1285b47481285c99634b9830bb5",  // 派驻监督管理二科
            "fd6eee2e8c8f4bea8da03fb8eab12b7a",  // 派驻监督管理三科
            "81d17e5131584097ab368aa85ac6c3fd" // 纪检监察一科
    );
    /**
     * 监察室/办案科
     */
    public static final List<String> DEPT_JCS_BAAN = List.of(
            "b98015ed627e474cac493c1dd481b0c8", // 纪检监察二科
            "1297ea9db70749b5b264a5226ff83c9e"  // 纪检监察三科
    );
    /**
     * 监察室室领导
     */
    public static final String DEPT_JCS_LEADER = "e066f22a68e046b988ace1dce489bf32";
    /**
     * 不在[监察室]下 [信息数据监督科]
     */
    public static final List<String> DEPT_JCS_XINXI_OTHER = List.of();

    /**
     * 隶属关和事业单位的人事政工科
     *
     * <p>
     * select id from sys_dept where name ='人事政工科'
     */
    public static final List<String> DEPT_LSG_RS = List.of(
            "21b3ca23905c4f6b89129ddacb53c5cf",
            "3d776cdb6e6b40ac8c631344c7fe8253",
            "78c83d0c46db4b4cb4666a29c721a174",
            "7bdd3d5356ac40659b47e90042496796",
            "9afdc968e5a94b78a190a68e6b71ef77",
            "cc5a38121e7b470ca43ef01a67050aa4",
            "d1f2807508f34e09bd794fde1351f51b",
            "f1a707b74c674cc9b8abdadd4b70f938"
    );
    /**
     * 职能处室的综合科(42)
     * <p>
     * select id from sys_dept where name ='综合科'
     */
    public static final List<String> DEPT_ZN_ZH = List.of("02d9f7c9dcb844a49df642df9c9cad3b", "03fa93f968ed4682b4a01bf83e6a71b1", "0ccbf945a9e64b6ea75d9c6234dd2b8e", "0fe91c7d063043c1be401efcf31060d4", "13f17bbeddc44a68b8ee2dc99496ac8e", "1408a9e667064953840114ee3b30d035", "1536e3be5e744d7098a69b87071c13b6", "18709ee7f86b46448f141f0f5273833f", "1c45f650c5504be2ad67c807b7501c0f", "25e7661aa3614d698ae01c2829a680b6", "2a6dc9f3020741bc89e578a4d32306ee", "2dab3d513b114fdfabd5c39062ef7e68", "33035099daf14c5bbca0514262c5fef0", "3310ae5e22d34099a36f16f9c2a33e8c", "4503f555351442eca2c1ba1bb3ac7c1b", "493d7998ea2546e18d0ee958de194e81", "4cd581fb601845aca2820fe5e7eddee5", "4e7d264ec1984cba8dbba211e39c1798", "594c620264ad4df5859f4007b1a4ef38", "5b101c4d2b3244b0b7ee4a5ab118b818", "5e4513664e24474d83dbd08c34bccc41", "69bd9f5499374b89a83470d6db5a2587", "792d9d22e19a434dad0068a6da847e6a", "7c9d8ff6cd2746249a8f79ff7db0029c", "8038fe70510b4c199ee8fd41ece59b1c", "84def33ac5b04575a7d405d3b13aa929", "8d5b61461311445895bc2b1f1e3e2e87", "941346cea6854966b3a87b7ef48ac970", "97647cfa4e034af0b9424accb39fc7e0", "9fbcbfe5c3654a598e7cf5cf807cc5ff", "a25a501e38494449a42083def0c54555", "a5d752ee0b324a9d9a0d0909850c8191", "afafeb9351d441d6b749294523ffa2df", "b06748194ed6404cb87a0a3526834e02", "b5a5195ec28e45f1857499557dd01524", "b9674bd340854fcc9156b20e5c1f1a0d", "c1122a9dbe16445b97b55560ca4326f3", "d1707302d8d842698063f1ed9546cba2", "d89d1d04cd124ffbb82eb881e6fc8db6", "de2ddd662b184c8b8042255ccd678d84", "ecba0d51345d482a93ab87b0241ca076", "f08dbd05124a4f6ea72a0d0771f5c649"
    );

    /**
     * 关领导(第三级) select name=“关领导”
     * <p>
     * SELECT d3.id
     * FROM sys_dept d1
     * JOIN sys_dept d2 ON d2.parent_id = d1.id
     * JOIN sys_dept d3 ON d3.parent_id = d2.id
     * WHERE d1.id = 'a9c326fca8c04e2197ee8b6c6d4d36b1' and d3.name = '关领导';
     */
    public static final List<String> DEPT_GUANG_LEADER = List.of("05a5177b17a548c5bd95775d32efe056", "0657b89e40694471a488617f3fe087ea", "0b7d0af83e1988ff47c421e7f97eeefa", "139d0e8c0a13b9c540e580146a20a050", "1af7a23002664fbb9b2b84900a352ec0", "1cf9bffcb194b28144ba79c102197b2c", "1f0fd38fbfbe465283d4fe2f88d25934", "1f152dc1fa814aadb4661741faca2d94", "25034139783b468e9f93f7050f383d8c", "3dd94c1a42a04b9bb3b3ab28d5618c79", "3f64cd939f76bf11426f0c28e8eb2828", "42073b3dd24fad8042f9c7f5c04fb2dd", "57b4bf4b0ca04e65bc8477b4978fc05b", "57fc9d3ec8ea4a5b939e0c4186e69456", "5c758bb9a3a681b2457c5459345db029", "5d4e8ccc212d4318926afea33366318b", "6236c6dc99434866a08ecf57e7caf0a6", "6ed5e8bc1832479c9d0bf1d699b82852", "714262d3c3278aa341f0168ec0401bd0", "73653505fa158b764c5f16fb3a52a9c5", "8aadcc0d08c28eca4e8c857148ada285", "94cfdf7cd08da5084dc216228f330b54", "9a0cd585ae2747898463d902c9298cbc", "9b21f144a4c343089fd11371c21bea21", "a21e753947d4b857448a98c6ff607b60", "a7747b065470446b9b494aaab7cc5ae9", "b3c02b60fb3849fc95f04263a829d2f0", "b42c63cd009044748b2989cc50e19ecd", "c4fc14ddff6885184ca9e61d121262c3", "ca1d28e66587a28b4e0650fb5c66770b", "d510bbc911864e4b81e369072798d148", "d6e2c2d55c7bb96049a28c63e943f101", "d8f4537d0fa99af3432003bb3acde10c", "eaf5835ab6778a444186b951bd275b3e", "eb0ea1f490504ebd9b3d230cab95e7e1", "f217daac66c0a68a478e132efd0fb629");
    /**
     * 处领导（第三级的 特殊：皇岗海关-）人事政工处的处领导）
     * <p>
     * select id from (SELECT d3.id
     * FROM sys_dept d1
     * JOIN sys_dept d2 ON d2.parent_id = d1.id
     * JOIN sys_dept d3 ON d3.parent_id = d2.id
     * WHERE d1.id = 'a9c326fca8c04e2197ee8b6c6d4d36b1'
     * and d3.name = '处领导'
     * union
     * select '1c0a75eb676c411786312c98f0ce6d0c' as id
     * ) as tmp;
     */
    public static final List<String> DEPT_CHULI_LEADER = List.of("0dd8beccc5cdb74f4f2c76cb28fe2d23", "0f2fccfb6d5f489299295e5b6a9219ad", "169b2849c34a4f96a211a8e146ef53a4", "17ed6882ad3a9127433e52296c058d9c", "1914908d95cb4e759ecb5a96be21992b", "2dd60c95be2894b343aeed77f2e2287b", "2ea28245d78a4f5ba5657a692a735e60", "301d30da89b5b54948a6775ce0e85799", "4d4fac7ba8e7418f9d0a78a46b3c9c00", "5435c77bd5c84a21882bdae3d1db1c56", "54629dd987d2b44047aa8e57887379f5", "5f4a776db2cf468fadb1690da976d73a", "5f8bb36c98da45e5bfc9644e7fea5fe5", "64c78497c474864a44919ca9b49cb261", "6cf8d659ecc24caaa108db0445eac196", "7329ae676c194acfb1b9e2d344eb82c7", "8083d83b8bf9488cb333d8db697e0201", "8e5857fce153895743cdf41cbbfb7155", "ad5f3c08429542388d45234b7eee813f", "ba35da9813cd46c3bb126ab950de821e", "bb7e28a8383e9a6b46935f3303728025", "c4edaacd149db4934f98f31ea676fe8c", "c78a68f9857f80d44a15f84401a4ad69", "c9cd754aa9b74434b8d46d9057dbc067", "ccc1dd64afd4882e4577bf9af11503f3", "ceb9d42dcc8c4e2ab616cc507e826b6f", "e45ba620555f450b8ed3f1c9c81ba900", "f2ef047262d84b088ec35c4ac430d81d", "f3cd2c2403cbab23463f6dd7ad05c420", "faf6ed8635e54745b682a6311d08ceda", "1c0a75eb676c411786312c98f0ce6d0c");
    /**
     * 室领导（第三级的 ）
     * <p>
     * SELECT d3.id
     * FROM sys_dept d1
     * JOIN sys_dept d2 ON d2.parent_id = d1.id
     * JOIN sys_dept d3 ON d3.parent_id = d2.id
     * WHERE d1.id = 'a9c326fca8c04e2197ee8b6c6d4d36b1'
     * and d3.name = '室领导';
     */
    public static final List<String> DEPT_SHI_LEADER = List.of("6a5e81846bbf454caa37b6cb84b866da", "9e3569fbc6ae4faf873aa799475f1d29", "e066f22a68e046b988ace1dce489bf32", "e668d4f28ff04f18938f9e76eeb0503f", "eaea811605ffa6ff468db87f91b0a81f");
    /**
     * 局领导（第三级）等于
     * <p>
     *SELECT d3.id
     * FROM sys_dept d1
     *          JOIN sys_dept d2 ON d2.parent_id = d1.id
     *          JOIN sys_dept d3 ON d3.parent_id = d2.id
     * WHERE d1.id = 'a9c326fca8c04e2197ee8b6c6d4d36b1'
     *   and d3.name = '局领导';
     */
    public static final List<String> DEPT_JU_LEADER = List.of("ae95f2fb87d34b83841e95e396221565");
    /**
     * 派驻纪检组（like ,深圳海关下的）
     * <p>
     * SELECT d2.id, d2.name
     * FROM sys_dept d1
     *          JOIN sys_dept d2 ON d2.parent_id = d1.id
     * WHERE d1.id = 'a9c326fca8c04e2197ee8b6c6d4d36b1'
     *   and d2.name like '%派驻纪检组%';
     */
    public static final List<String> DEPT_PZJJZ = List.of("0bd3de03f5e8a5c24440507cf6947bb6", "0ca64b4bd9959fe44430ca7d8cc9e3f6", "0e68cab9eda884144d2374db15f58194", "1294e0bf5943aa39454c15107ebf4b77", "301c366ede4bab344893291496e6ad71", "37736d7e3bd2b9a34372be094ee25d4c", "3bd4ba41d9dea3b741fb23cf4dd6c8ae", "426a50b26d5481fa45d0d24258d163d1", "4d5466b8a4b7b72b457eafa366028bcc", "61e947784701afa543b632fbe81c2741", "74898f676142ad4b4ffded71dc69f100", "74e38e60c3f1928e48371e711ef0d89c", "7b77a71f46289809445016ea56318007", "7b8440da93fbba284550400b7b9a10dc", "84b26e86797fb0ff4c004f37f0396651", "8cabf394b64baf434272bded51822e33", "91ef0d411d11ab6441cda19ced1ab2c8", "9f0528ad67bba03c4a25eeafa7f6ea87", "a464ee4ffd238788462e013178c5a26b", "a6547fb844488eaf4d7a7d33a8f88c88", "ab17d39f95ba9b4f4eac4bbfe77d9039", "bb148b3e6597945047865c021490a03b", "c162d6b2cf29b24744be6a7627af4eda", "c2e0fee28d5fa05540523df9954d004b", "c694eea6c413874848f0fef352e9a37d", "dc29126d2d9fb7b64d8da21134563c9d", "dc586571c795b8cf41a28f6972644579", "e1d3fe97f661b0744cd023d1f129180b", "ed19d50f2992b8a5466cc8da943ffb28", "fad23b07b82a8ab6481f65e4a5c00a79", "fd7f71a1bb5785664af6732ace36a0c5");
    /**
     * 巡察办->巡察科
     * <p>
     * SELECT d2.id, d2.name
     * FROM sys_dept d1
     *          JOIN sys_dept d2 ON d2.parent_id = d1.id
     * WHERE d1.id = 'a9c326fca8c04e2197ee8b6c6d4d36b1'
     *   and d2.name = '巡察办';
     */
    public static final List<String> DEPT_XUNCHABAN = List.of("d242d834a8b28abe4ddd08348496b1eb");
    /**
     * 机关党委下面的综合科
     * <p>
     * SELECT d2.id,
     *        d2.name,
     *        d2.parent_id,
     *        d3.id,
     *        d3.name,
     *        d3.parent_id,
     *        d4.id,
     *        d4.name,
     *        d4.parent_id
     * FROM sys_dept d1
     *          left JOIN sys_dept d2 ON d2.parent_id = d1.id
     *          left JOIN sys_dept d3 ON d3.parent_id = d2.id
     *          left JOIN sys_dept d4 ON d4.parent_id = d3.id
     * WHERE d1.id = 'be66560139d548b8b19d9563f6c1b08f'
     *   and d2.name = '综合科';
     */
    public static final List<String> DEPT_JGDW_ZH = List.of("7c9d8ff6cd2746249a8f79ff7db0029c");
    /**
     * 人事处的综合科（深圳海关下的）
     * <p>
     * SELECT d2.id,
     *        d2.name,
     *        d2.parent_id,
     *        d3.id,
     *        d3.name,
     *        d3.parent_id,
     *        d4.id,
     *        d4.name,
     *        d4.parent_id
     * FROM sys_dept d1
     *          left JOIN sys_dept d2 ON d2.parent_id = d1.id
     *          left JOIN sys_dept d3 ON d3.parent_id = d2.id
     *          left JOIN sys_dept d4 ON d4.parent_id = d3.id
     * WHERE d1.id = 'be66560139d548b8b19d9563f6c1b08f'
     *   and d2.name = '综合科';
     */
    public static final List<String> DEPT_RSC_ZH = List.of("a5d752ee0b324a9d9a0d0909850c8191");

    /**
     * 隶属关和事业单位的关领导、处领导、室领导、单位
     */
    public static final List<String> DEPT_LSG_LEADER = Stream.of(DEPT_GUANG_LEADER, DEPT_CHULI_LEADER, DEPT_SHI_LEADER, DEPT_JU_LEADER, DEPT_PZJJZ, DEPT_XUNCHABAN, DEPT_JGDW_ZH, DEPT_RSC_ZH).flatMap(List::stream).toList();
    // 角色名称常量
    public static final String ROLE_XINXI = "信息数据监督科角色";
    public static final String ROLE_ANJIAN = "案件管理科角色";
    public static final String ROLE_PAIZHU = "派驻监督科角色";
    public static final String ROLE_BAAN = "办案科角色";
    public static final String ROLE_XUNCHATB = "巡查填报权限";
    public static final String ROLE_XUNCHASP = "巡查审批权限";
    public static final String ROLE_DANGLIAN = "党廉使用角色";
    public static final String ROLE_HUAXIANG = "画像角色";
    public static final String ROLE_ADMIN = "管理员权限";

    // 所有角色列表
    public static final List<String> ALL_ROLES = Arrays.asList(
            ROLE_XINXI,
            ROLE_ANJIAN,
            ROLE_PAIZHU,
            ROLE_BAAN,
            ROLE_XUNCHATB,
            ROLE_XUNCHASP,
            ROLE_DANGLIAN,
            ROLE_HUAXIANG,
            ROLE_ADMIN
    );


} 