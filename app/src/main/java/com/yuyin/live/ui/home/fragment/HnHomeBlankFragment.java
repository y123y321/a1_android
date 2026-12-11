package com.yuyin.live.ui.home.fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.yuyin.live.R;

public class HnHomeBlankFragment extends Fragment {

    public void scrollToTop() {
        if (mSkillFragment != null) {
            mSkillFragment.scrollToTop();
        }
    }

    private HnHomeRecommondSkillNewFragment mSkillFragment;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        return View.inflate(getActivity(), R.layout.fragment_home_blank, null);
    }

    public boolean isShowSkill() {
        if (mSkillFragment == null) {
            return false;
        }
        return !mSkillFragment.isHidden();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        mSkillFragment = HnHomeRecommondSkillNewFragment.newInstance();

        getChildFragmentManager()
                .beginTransaction()
                .add(R.id.mHomeBlankFrame, mSkillFragment)
                .commitAllowingStateLoss();
    }

    public void pageResume() {
        if (mSkillFragment != null){
            ((HnHomeRecommondSkillNewFragment) mSkillFragment).pageResume();
        }
    }

    public void pagePause() {
        if (mSkillFragment != null){
            ((HnHomeRecommondSkillNewFragment) mSkillFragment).pagePause();
            ((HnHomeRecommondSkillNewFragment) mSkillFragment).stopPlayingVoice();
        }
    }
}
