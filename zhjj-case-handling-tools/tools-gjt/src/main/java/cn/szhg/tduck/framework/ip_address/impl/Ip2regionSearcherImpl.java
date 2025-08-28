///*
// * Copyright (c) 2019-2029, Dreamlu 卢春梦 (596392912@qq.com & www.dreamlu.net).
// * <p>
// * Licensed under the GNU LESSER GENERAL PUBLIC LICENSE 3.0;
// * you may not use this file except in compliance with the License.
// * You may obtain a copy of the License at
// * <p>
// * http://www.gnu.org/licenses/lgpl.html
// * <p>
// * Unless required by applicable law or agreed to in writing, software
// * distributed under the License is distributed on an "AS IS" BASIS,
// * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
// * See the License for the specific language governing permissions and
// * limitations under the License.
// */
//
//package cn.szhg.tduck.framework.ip_address.impl;
//
//import cn.hutool.core.io.resource.ResourceUtil;
//import cn.szhg.tduck.common.exception.BaseException;
//import cn.szhg.tduck.framework.ip_address.core.Ip2regionSearcher;
//import cn.szhg.tduck.framework.ip_address.core.IpInfo;
//import cn.szhg.tduck.framework.ip_address.core.Searcher;
//import cn.szhg.tduck.framework.ip_address.util.IpInfoUtils;
//
//
//import java.io.IOException;
//
///**
// * ip2region 初始化
// *
// * @author dream.lu
// */
//public class Ip2regionSearcherImpl implements Ip2regionSearcher {
//    private final Searcher searcher;
//
//    public Ip2regionSearcherImpl() {
//        byte[] bytes = ResourceUtil.readBytes("ip2region.xdb");
//        try {
//            this.searcher = Searcher.newWithBuffer(bytes);
//        } catch (IOException e) {
//            throw new RuntimeException(e);
//        }
//    }
//
//
//    @Override
//    public IpInfo memorySearch(long ip) {
//        try {
//            return IpInfoUtils.toIpInfo(searcher.search(ip));
//        } catch (IOException e) {
//            throw new BaseException("ip2region search error", e);
//        }
//    }
//
//    @Override
//    public IpInfo memorySearch(String ip) {
//        try {
//            return IpInfoUtils.toIpInfo(searcher.search(ip));
//        } catch (IOException e) {
//            throw new BaseException("ip2region search error", e);
//        }
//    }
//
//
//}
