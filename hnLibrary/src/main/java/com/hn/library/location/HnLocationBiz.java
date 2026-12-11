package com.hn.library.location;

import android.Manifest;
import android.content.Context;
import android.content.pm.PackageManager;
import android.location.Criteria;
import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;
import android.os.Bundle;
import android.text.TextUtils;

import androidx.annotation.NonNull;
import androidx.core.app.ActivityCompat;

import com.google.gson.Gson;
import com.hn.library.control.HnAppConfigUtil;
import com.hn.library.control.HnUserControl;
import com.hn.library.utils.HnLogUtils;
import com.hn.library.utils.HnPrefUtils;
import com.hn.library.utils.HnUiUtils;
import com.orhanobut.hawk.Hawk;
import com.tencent.map.geolocation.TencentLocation;
import com.tencent.map.geolocation.TencentLocationListener;
import com.tencent.map.geolocation.TencentLocationManager;
import com.tencent.map.geolocation.TencentLocationRequest;

import java.text.DecimalFormat;

/**
 * Version:  1.0.0
 */
public class HnLocationBiz {


    private TencentLocationManager locationClient;//定位客户端
    private TencentLocationRequest mLocationRequest;

    private OnLocationListener listneer;
    private String TAG = "LocationBiz";

    private final static String LOCATION_INFO = "location_info";

    private HnLocationBiz() {

    }

    public static class LocationBizHolder {
        private static HnLocationBiz instance = new HnLocationBiz();
    }

    public static HnLocationBiz getInsrance() {
        return LocationBizHolder.instance;
    }


    public void startLocation(Context context) {
        initLocation(context);
    }

    /**
     * 初始化定位
     *
     * @author hongming.wang
     * @since 2.8.0
     */
    private void initLocation(Context context) {
        if (locationClient == null) {
            locationClient = TencentLocationManager.getInstance(context);
            // 设置定位监听
        }
        if (mLocationRequest == null) {
            mLocationRequest = TencentLocationRequest.create();
            mLocationRequest.setRequestLevel(TencentLocationRequest.REQUEST_LEVEL_ADMIN_AREA);
        }
        locationClient.requestLocationUpdates(mLocationRequest, locationListener);
    }


    /**
     * 定位监听
     */
    TencentLocationListener locationListener = new TencentLocationListener() {

        @Override
        public void onLocationChanged(TencentLocation loc, int i, String s) {
            if (null != loc) {
                stopLocation();
                if (i== TencentLocation.ERROR_OK) {
                    //解析定位结果
                    if(TextUtils.isEmpty(loc.getCity())){
                        if (listneer != null) {
                            listneer.onLocationFail("",-1);
                        }
                        HnLogUtils.i(TAG, "定位错误码：-1" );
                        return;
                    }
                    DecimalFormat df = new DecimalFormat("######0.000000");
                    String latitudeResult = df.format(loc.getLatitude());
                    String longitudeResult = df.format(loc.getLongitude());
                    HnAppConfigUtil.updateUserLocation( loc.getCity(),loc.getProvince(),  loc.getDistrict());
                    if (listneer != null) {
                        listneer.onLocationSuccess(loc.getProvince(), loc.getCity(), loc.getDistrict(), latitudeResult, longitudeResult);
                    }
                    setLocation(new HnLocationEntity(latitudeResult, longitudeResult, loc.getCity(), loc.getProvince(), loc.getDistrict()));
                    HnLogUtils.i(TAG, "定位到当前城市:" +  loc.getCity());
                } else {
                    HnLogUtils.i(TAG, "定位错误码：" + i + "错误信息：" + s);
                    if (listneer != null) {
                        listneer.onLocationFail(s, i);
                    }
                }

            }
        }

        @Override
        public void onStatusUpdate(String s, int i, String s1) {

        }
    };


    /**
     * 停止定位
     */
    public void stopLocation() {
        if (locationClient != null) {
            locationClient.removeUpdates(locationListener);
        }
    }

    public interface OnLocationListener {

        void onLocationSuccess(String province, String city, String address, String latitudeResult, String longitudeResult);

        void onLocationFail(String errorRease, int code);
    }

    public void setOnLocationListener(OnLocationListener listneer) {
        this.listneer = listneer;
    }


    public static HnLocationEntity getLocation() {

        if (Hawk.contains(LOCATION_INFO)) {
            HnLocationEntity entity = Hawk.get(LOCATION_INFO);
           /* if (entity==null||TextUtils.isEmpty(entity.getmCity())) {
                entity = new TxLocationEntity("0.00", "0.00", "深圳", "广东", false);
            }*/
            return entity;
        }

        return null;

    }

    public static void setLocation(HnLocationEntity entity) {
        if (entity == null) {
//            entity = new TxLocationEntity("0.00", "0.00", "深圳", "广东", false);
            return;
        }
        Hawk.put(LOCATION_INFO, entity);
    }


    /* 获取定位方法 */
    public void getPhoneLocation() {
        //1.获取系统LocationManager服务
        LocationManager locationManager = (LocationManager) HnUiUtils.getContext().getSystemService(Context.LOCATION_SERVICE);

        Criteria criteria = new Criteria();
        criteria.setAccuracy(Criteria.ACCURACY_COARSE);//低精度，中精度高精度获取不到location。
        criteria.setAltitudeRequired(false);//不要求海拔
        criteria.setBearingRequired(false);//不要求方位
        criteria.setCostAllowed(true);//允许有花费
        criteria.setPowerRequirement(Criteria.POWER_LOW);//低功耗

        String locationProvider = locationManager.getBestProvider(criteria, true);
        if (ActivityCompat.checkSelfPermission(HnUiUtils.getContext(),
                Manifest.permission.ACCESS_FINE_LOCATION) != PackageManager.PERMISSION_GRANTED
                && ActivityCompat.checkSelfPermission(HnUiUtils.getContext(), Manifest.permission.ACCESS_COARSE_LOCATION) != PackageManager.PERMISSION_GRANTED) {
            return;
        }
        //2.获取GPS最近的定位信息
        Location location = locationManager.getLastKnownLocation(locationProvider);
        //3.将location里面的位置信息展示在edittext中
        //4.设置没两秒获取一次GPS的定位信息
        locationManager.requestLocationUpdates(LocationManager.GPS_PROVIDER, 2000, 0, new LocationListener() {
            @Override
            public void onLocationChanged(@NonNull Location location) {
                //当GPS定位信息发生改变时，更新位置
            }

            @Override
            public void onStatusChanged(String provider, int status, Bundle extras) {

            }

            @Override
            public void onProviderEnabled(@NonNull String provider) {
                //当GPS LocationProvider可用时，更新位置
            }

            @Override
            public void onProviderDisabled(@NonNull String provider) {
            }
        });
    }
}
