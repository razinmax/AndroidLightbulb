package com.example.androidlightbulb.presenter.ui

import android.content.Context
import android.os.Bundle
import android.view.View
import android.widget.AdapterView
import android.widget.ArrayAdapter
import android.widget.SeekBar
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import com.example.androidlightbulb.R
import com.example.androidlightbulb.databinding.FragmentMainBinding
import com.example.androidlightbulb.di.ViewModelFactory
import com.example.androidlightbulb.di.appComponent
import com.example.androidlightbulb.presenter.viewmodel.MainViewModel
import dev.androidbroadcast.vbpd.viewBinding
import javax.inject.Inject

class MainFragment : Fragment(R.layout.fragment_main) {

    private val binding by viewBinding(FragmentMainBinding::bind)

    @Inject
    lateinit var viewModelFactory: ViewModelFactory

    private val viewModel: MainViewModel by viewModels { viewModelFactory }

    override fun onAttach(context: Context) {
        super.onAttach(context)
        context.appComponent.inject(this)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {

        viewModel.isOn.observe(viewLifecycleOwner) {
            binding.switchLightbulb.isChecked = it
        }

        viewModel.brightness.observe(viewLifecycleOwner) {
            binding.seekBar.progress = it
        }

        viewModel.brightnessConfig.observe(viewLifecycleOwner) {
            binding.seekBar.max = it.max
        }

        viewModel.colorNames.observe(viewLifecycleOwner) { names ->
            val adapter = ArrayAdapter(
                requireContext(),
                android.R.layout.simple_spinner_item,
                names
            )
            adapter.setDropDownViewResource(
                android.R.layout.simple_spinner_dropdown_item
            )
            binding.spinner.adapter = adapter
        }

        viewModel.currentColorName.observe(viewLifecycleOwner) { name ->
            val position =
                (binding.spinner.adapter as? ArrayAdapter<String>)
                    ?.getPosition(name) ?: return@observe
            binding.spinner.setSelection(position)
        }

        binding.switchLightbulb.setOnCheckedChangeListener { _, isChecked ->
            viewModel.onPowerChanged(isChecked)
        }

        binding.seekBar.setOnSeekBarChangeListener(
            object : SeekBar.OnSeekBarChangeListener {
                override fun onProgressChanged(
                    seekBar: SeekBar?,
                    progress: Int,
                    fromUser: Boolean
                ) {
                    if (fromUser) {
                        viewModel.onBrightnessChanged(progress)
                    }
                }

                override fun onStartTrackingTouch(seekBar: SeekBar?) {}
                override fun onStopTrackingTouch(seekBar: SeekBar?) {}
            }
        )

        binding.spinner.onItemSelectedListener =
            object : AdapterView.OnItemSelectedListener {
                override fun onItemSelected(
                    parent: AdapterView<*>?,
                    view: View?,
                    position: Int,
                    id: Long
                ) {
                    val name =
                        parent?.getItemAtPosition(position) as String
                    viewModel.onColorNameSelected(name)
                }

                override fun onNothingSelected(parent: AdapterView<*>?) {}
            }
    }
}