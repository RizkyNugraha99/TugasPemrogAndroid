package com.example.mydataapp;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.navigation.fragment.NavHostFragment;

import android.content.Context;
import android.content.SharedPreferences;
import android.widget.ArrayAdapter;
import android.widget.Toast;

import java.util.ArrayList;
import java.util.List;

import com.example.mydataapp.databinding.FragmentSecondBinding;

public class SecondFragment extends Fragment {

    private FragmentSecondBinding binding;
    private SharedPreferences sharedPreferences;
    private List<String> dataList;
    private ArrayAdapter<String> adapter;

    @Override
    public View onCreateView(
            @NonNull LayoutInflater inflater, ViewGroup container,
            Bundle savedInstanceState
    ) {
        binding = FragmentSecondBinding.inflate(inflater, container, false);
        sharedPreferences = requireContext().getSharedPreferences("MyDataAppPrefs", Context.MODE_PRIVATE);
        
        dataList = new ArrayList<>();
        adapter = new ArrayAdapter<>(requireContext(), android.R.layout.simple_list_item_1, dataList);
        binding.listView.setAdapter(adapter);

        return binding.getRoot();
    }

    public void onViewCreated(@NonNull View view, Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        String username = sharedPreferences.getString("username", "User");
        binding.tvWelcome.setText(getString(R.string.welcome) + ", " + username);

        binding.btnTambah.setOnClickListener(v -> {
            String nim = binding.etNim.getText().toString();
            String nama = binding.etNama.getText().toString();
            String prodi = binding.etProdi.getText().toString();
            String kelas = binding.etKelas.getText().toString();
            String alamat = binding.etAlamat.getText().toString();
            String email = binding.etEmail.getText().toString();

            if (nim.isEmpty() || nama.isEmpty() || prodi.isEmpty() || kelas.isEmpty() || alamat.isEmpty() || email.isEmpty()) {
                Toast.makeText(requireContext(), R.string.error_empty, Toast.LENGTH_SHORT).show();
            } else {
                String entry = String.format("NIM: %s\nNama: %s\nProdi: %s\nKelas: %s\nAlamat: %s\nEmail: %s",
                        nim, nama, prodi, kelas, alamat, email);
                dataList.add(entry);
                adapter.notifyDataSetChanged();
                
                // Clear inputs
                binding.etNim.setText("");
                binding.etNama.setText("");
                binding.etProdi.setText("");
                binding.etKelas.setText("");
                binding.etAlamat.setText("");
                binding.etEmail.setText("");
            }
        });

        binding.btnLogout.setOnClickListener(v -> {
            SharedPreferences.Editor editor = sharedPreferences.edit();
            editor.putBoolean("isLoggedIn", false);
            editor.apply();

            NavHostFragment.findNavController(SecondFragment.this)
                    .navigate(R.id.action_SecondFragment_to_FirstFragment);
        });
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }

}